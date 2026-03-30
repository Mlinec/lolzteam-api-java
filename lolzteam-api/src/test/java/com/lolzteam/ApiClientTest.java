package com.lolzteam;

import com.fasterxml.jackson.databind.JsonNode;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the core client: config, proxy, error types, rate limiter, retry, on_retry.
 */
class ApiClientTest {

    // ── RetryConfig defaults ──

    @Test
    void retryConfigDefaultValues() {
        RetryConfig cfg = new RetryConfig();
        assertEquals(5, cfg.getMaxRetries());
        assertEquals(1000, cfg.getBaseDelayMs());
        assertEquals(60_000, cfg.getMaxDelayMs());
    }

    @Test
    void retryConfigCustomValues() {
        RetryConfig cfg = new RetryConfig(10, 2000, 120_000);
        assertEquals(10, cfg.getMaxRetries());
        assertEquals(2000, cfg.getBaseDelayMs());
        assertEquals(120_000, cfg.getMaxDelayMs());
    }

    // ── ApiClient builder ──

    @Test
    void apiClientBuilderDefault() throws Exception {
        ApiClient client = ApiClient.builder("https://example.com", "test-token").build();
        assertNotNull(client);
    }

    @Test
    void apiClientBuilderWithProxy() throws Exception {
        ApiClient client = ApiClient.builder("https://example.com", "test-token")
                .proxy("socks5://127.0.0.1:1080")
                .build();
        assertNotNull(client);
    }

    @Test
    void apiClientBuilderWithRetryConfig() throws Exception {
        ApiClient client = ApiClient.builder("https://example.com", "test-token")
                .retryConfig(new RetryConfig(10, 500, 30_000))
                .build();
        assertNotNull(client);
    }

    @Test
    void apiClientBuilderNoRetry() throws Exception {
        ApiClient client = ApiClient.builder("https://example.com", "test-token")
                .noRetry()
                .build();
        assertNotNull(client);
    }

    @Test
    void apiClientBuilderInvalidProxy() {
        assertThrows(LolzteamException.ConfigException.class, () ->
            ApiClient.builder("https://example.com", "test-token")
                    .proxy("ftp://invalid:1234")
                    .build()
        );
    }

    // ── LolzteamClient builder ──

    @Test
    void lolzteamClientCreate() throws Exception {
        LolzteamClient client = LolzteamClient.create("test-token");
        assertNotNull(client.forum());
        assertNotNull(client.market());
    }

    @Test
    void lolzteamClientBuilderFull() throws Exception {
        AtomicInteger retryCount = new AtomicInteger(0);
        LolzteamClient client = LolzteamClient.builder("test-token")
                .forumProxy("socks5://127.0.0.1:1080")
                .marketProxy("http://127.0.0.1:8080")
                .maxRetries(3)
                .baseDelayMs(500)
                .maxDelayMs(10_000)
                .timeout(Duration.ofSeconds(15))
                .forumRateLimit(100)
                .marketRateLimit(50)
                .marketSearchRateLimit(10)
                .onRetry(info -> retryCount.incrementAndGet())
                .build();
        assertNotNull(client.forum());
        assertNotNull(client.market());
    }

    @Test
    void lolzteamClientBuilderNoRateLimit() throws Exception {
        LolzteamClient client = LolzteamClient.builder("test-token")
                .noRateLimit()
                .build();
        assertNotNull(client);
    }

    @Test
    void lolzteamClientBuilderSharedProxy() throws Exception {
        LolzteamClient client = LolzteamClient.builder("test-token")
                .proxy("http://127.0.0.1:8080")
                .build();
        assertNotNull(client);
    }

    // ── Error types ──

    @Test
    void httpException() {
        LolzteamException.HttpException e = new LolzteamException.HttpException("timeout", new IOException("timeout"));
        assertNull(e.getStatusCode());
        assertFalse(e.isRetryable());
    }

    @Test
    void authException() {
        LolzteamException.AuthException e = new LolzteamException.AuthException("bad token");
        assertEquals(401, e.getStatusCode());
        assertTrue(e.isAuth());
        assertFalse(e.isRetryable());
    }

    @Test
    void forbiddenException() {
        LolzteamException.ForbiddenException e = new LolzteamException.ForbiddenException("no access");
        assertEquals(403, e.getStatusCode());
        assertFalse(e.isRetryable());
    }

    @Test
    void notFoundException() {
        LolzteamException.NotFoundException e = new LolzteamException.NotFoundException("not here");
        assertEquals(404, e.getStatusCode());
        assertTrue(e.isNotFound());
    }

    @Test
    void rateLimitedException() {
        LolzteamException.RateLimitedException e = new LolzteamException.RateLimitedException(3);
        assertEquals(429, e.getStatusCode());
        assertTrue(e.isRateLimit());
        assertTrue(e.isRetryable());
        assertEquals(3, e.getAttempts());
    }

    @Test
    void retryExhaustedException() {
        LolzteamException.ApiException inner = new LolzteamException.ApiException(502, "bad gateway");
        LolzteamException.RetryExhaustedException e = new LolzteamException.RetryExhaustedException(5, inner);
        assertEquals(5, e.getAttempts());
        assertEquals(inner, e.getLastError());
        assertEquals(502, e.getStatusCode());
    }

    @Test
    void apiExceptionIsRetryable() {
        assertTrue(new LolzteamException.ApiException(429, "").isRetryable());
        assertTrue(new LolzteamException.ApiException(502, "").isRetryable());
        assertTrue(new LolzteamException.ApiException(503, "").isRetryable());
        assertTrue(new LolzteamException.ApiException(504, "").isRetryable());
        assertFalse(new LolzteamException.ApiException(400, "").isRetryable());
        assertFalse(new LolzteamException.ApiException(500, "").isRetryable());
    }

    @Test
    void configException() {
        LolzteamException.ConfigException e = new LolzteamException.ConfigException("bad proxy");
        assertNull(e.getStatusCode());
    }

    // ── RateLimiter ──

    @Test
    void rateLimiterAcquire() throws Exception {
        RateLimiter limiter = new RateLimiter(600); // 10/sec
        // Should be able to acquire quickly
        limiter.acquire();
        limiter.acquire();
        limiter.acquire();
    }

    @Test
    void rateLimiterTryAcquire() {
        RateLimiter limiter = new RateLimiter(60); // 1/sec
        assertTrue(limiter.tryAcquire());
    }

    @Test
    void rateLimiterExhausts() {
        // 1 request per minute — only 1 token available
        RateLimiter limiter = new RateLimiter(1);
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire());
    }

    // ── RetryInfo ──

    @Test
    void retryInfoToString() {
        RetryInfo info = new RetryInfo(1, 1000, "GET", "/test", 429);
        String s = info.toString();
        assertTrue(s.contains("attempt=1"));
        assertTrue(s.contains("429"));
    }

    @Test
    void retryInfoGetters() {
        RetryInfo info = new RetryInfo(2, 5000, "POST", "/api/test", 503);
        assertEquals(2, info.getAttempt());
        assertEquals(5000, info.getDelayMs());
        assertEquals("POST", info.getMethod());
        assertEquals("/api/test", info.getPath());
        assertEquals(503, info.getStatus());
    }

    // ── Backoff computation ──

    @Test
    void computeBackoffValues() {
        // Attempt 0: base * 2^0 + jitter = base..2*base
        long delay0 = ApiClient.computeBackoff(1000, 60_000, 0);
        assertTrue(delay0 >= 1000 && delay0 <= 2000, "delay0=" + delay0);

        // Attempt 1: base * 2^1 + jitter = 2000..3000
        long delay1 = ApiClient.computeBackoff(1000, 60_000, 1);
        assertTrue(delay1 >= 2000 && delay1 <= 3000, "delay1=" + delay1);

        // Should cap at max
        long delayMax = ApiClient.computeBackoff(1000, 5000, 10);
        assertTrue(delayMax <= 5000, "delayMax=" + delayMax);
    }

    // ── Mock server tests ──

    @Test
    void successfulRequest() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"user\":{\"user_id\":1}}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            JsonNode result = client.request("get", "/test", null, null, JsonNode.class);
            assertNotNull(result);
            assertEquals(1, result.get("user").get("user_id").asInt());

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertNotNull(req);
            assertTrue(req.getHeader("Authorization").contains("Bearer test-token"));
        } finally {
            server.shutdown();
        }
    }

    @Test
    void retryOn429() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(429).setBody("{\"error\":\"rate limited\"}"));
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            AtomicInteger retryCount = new AtomicInteger(0);
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(3, 50, 200))
                    .onRetry(info -> retryCount.incrementAndGet())
                    .build();

            JsonNode result = client.request("get", "/test", null, null, JsonNode.class);
            assertNotNull(result);
            assertTrue(result.get("ok").asBoolean());
            assertEquals(1, retryCount.get());
        } finally {
            server.shutdown();
        }
    }

    @Test
    void retryOn502() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(502).setBody("bad gateway"));
        server.enqueue(new MockResponse().setResponseCode(502).setBody("bad gateway"));
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(5, 50, 200))
                    .build();

            JsonNode result = client.request("get", "/test", null, null, JsonNode.class);
            assertTrue(result.get("ok").asBoolean());
        } finally {
            server.shutdown();
        }
    }

    @Test
    void retryOn503() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(503).setBody("unavailable"));
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            AtomicInteger retryCount = new AtomicInteger(0);
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(3, 50, 200))
                    .onRetry(info -> {
                        retryCount.incrementAndGet();
                        assertNotNull(info.getStatus());
                        assertEquals(503, info.getStatus());
                    })
                    .build();

            JsonNode result = client.request("get", "/test", null, null, JsonNode.class);
            assertTrue(result.get("ok").asBoolean());
            assertEquals(1, retryCount.get());
        } finally {
            server.shutdown();
        }
    }

    @Test
    void retryExhausted() throws Exception {
        MockWebServer server = new MockWebServer();
        for (int i = 0; i < 5; i++) {
            server.enqueue(new MockResponse().setResponseCode(503).setBody("unavailable"));
        }
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(2, 50, 200))
                    .build();

            LolzteamException.RetryExhaustedException ex = assertThrows(
                    LolzteamException.RetryExhaustedException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class)
            );
            assertTrue(ex.getAttempts() >= 2);
        } finally {
            server.shutdown();
        }
    }

    @Test
    void noRetryOn429ExhaustsImmediately() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(429).setBody("{\"error\":\"rate limited\"}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            assertThrows(LolzteamException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
        } finally {
            server.shutdown();
        }
    }

    @Test
    void authError401() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(401)
                .setBody("{\"error\":{\"message\":\"invalid token\"}}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "bad-token")
                    .noRetry()
                    .build();

            LolzteamException.AuthException ex = assertThrows(LolzteamException.AuthException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
            assertTrue(ex.getMessage().contains("invalid token"));
            assertEquals(401, ex.getStatusCode());
            assertTrue(ex.isAuth());
        } finally {
            server.shutdown();
        }
    }

    @Test
    void forbidden403() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(403)
                .setBody("{\"error\":{\"message\":\"forbidden\"}}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            assertThrows(LolzteamException.ForbiddenException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
        } finally {
            server.shutdown();
        }
    }

    @Test
    void notFound404() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(404)
                .setBody("{\"error\":{\"message\":\"not found\"}}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            LolzteamException.NotFoundException ex = assertThrows(
                    LolzteamException.NotFoundException.class,
                    () -> client.request("get", "/nonexistent", null, null, JsonNode.class));
            assertTrue(ex.isNotFound());
            assertEquals(404, ex.getStatusCode());
        } finally {
            server.shutdown();
        }
    }

    @Test
    void retryAfterHeader() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(429)
                .setHeader("Retry-After", "1")
                .setBody("{\"error\":\"rate limited\"}"));
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            long start = System.currentTimeMillis();
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(3, 50, 5000))
                    .build();

            JsonNode result = client.request("get", "/test", null, null, JsonNode.class);
            long elapsed = System.currentTimeMillis() - start;
            assertTrue(result.get("ok").asBoolean());
            // Should have waited ~1 second for Retry-After
            assertTrue(elapsed >= 800, "Should respect Retry-After header, elapsed=" + elapsed);
        } finally {
            server.shutdown();
        }
    }

    @Test
    void queryParameters() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            java.util.List<String[]> query = java.util.Arrays.asList(
                    new String[]{"page", "1"},
                    new String[]{"limit", "10"}
            );

            client.request("get", "/test", query, null, JsonNode.class);

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertNotNull(req);
            String url = req.getRequestUrl().toString();
            assertTrue(url.contains("page=1"));
            assertTrue(url.contains("limit=10"));
        } finally {
            server.shutdown();
        }
    }

    @Test
    void searchRequestUsesSearchRateLimiter() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .rateLimit(600)
                    .searchRateLimit(60)
                    .build();

            JsonNode result = client.requestSearch("get", "/search", null, null, JsonNode.class);
            assertTrue(result.get("ok").asBoolean());
        } finally {
            server.shutdown();
        }
    }

    @Test
    void postRequest() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"created\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            JsonNode result = client.request("post", "/test", null, null, JsonNode.class);
            assertTrue(result.get("created").asBoolean());

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertEquals("POST", req.getMethod());
        } finally {
            server.shutdown();
        }
    }

    @Test
    void putRequest() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"updated\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            JsonNode result = client.request("put", "/test", null, null, JsonNode.class);
            assertTrue(result.get("updated").asBoolean());

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertEquals("PUT", req.getMethod());
        } finally {
            server.shutdown();
        }
    }

    @Test
    void deleteRequest() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"deleted\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            JsonNode result = client.request("delete", "/test", null, null, JsonNode.class);
            assertTrue(result.get("deleted").asBoolean());

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertEquals("DELETE", req.getMethod());
        } finally {
            server.shutdown();
        }
    }

    @Test
    void responseAsString() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"hello\":\"world\"}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            String result = client.request("get", "/test", null, null, String.class);
            assertTrue(result.contains("hello"));
        } finally {
            server.shutdown();
        }
    }

    @Test
    void onRetryCallbackReceivesCorrectInfo() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(429).setBody("{\"error\":\"rate limited\"}"));
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            AtomicInteger called = new AtomicInteger(0);
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(3, 50, 200))
                    .onRetry(info -> {
                        called.incrementAndGet();
                        assertEquals(1, info.getAttempt());
                        assertEquals("get", info.getMethod());
                        assertEquals("/test", info.getPath());
                        assertEquals(429, info.getStatus());
                        assertTrue(info.getDelayMs() > 0);
                    })
                    .build();

            client.request("get", "/test", null, null, JsonNode.class);
            assertEquals(1, called.get());
        } finally {
            server.shutdown();
        }
    }
}
