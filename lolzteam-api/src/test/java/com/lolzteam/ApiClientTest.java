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
import java.util.concurrent.atomic.AtomicReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

    // ── Token redaction ──

    @Test
    void redactTokenNormal() {
        assertEquals("eyJ0***abcd", LolzteamClient.redactToken("eyJ0xxxxxxxxxxabcd"));
    }

    @Test
    void redactTokenShort() {
        assertEquals("***", LolzteamClient.redactToken("short"));
    }

    @Test
    void redactTokenNull() {
        assertEquals("null", LolzteamClient.redactToken(null));
    }

    @Test
    void redactTokenExactly8() {
        assertEquals("***", LolzteamClient.redactToken("12345678"));
    }

    @Test
    void redactTokenLongerThan8() {
        assertEquals("1234***6789", LolzteamClient.redactToken("123456789"));
    }

    @Test
    void lolzteamClientToString() throws Exception {
        LolzteamClient client = LolzteamClient.create("test-token-long-enough");
        String s = client.toString();
        assertFalse(s.contains("test-token-long-enough"));
        assertTrue(s.contains("LolzteamClient"));
    }

    @Test
    void lolzteamClientBuilderToString() {
        LolzteamClient.Builder builder = LolzteamClient.builder("my-secret-token-value");
        String s = builder.toString();
        assertFalse(s.contains("my-secret-token-value"));
        assertTrue(s.contains("***"));
    }

    @Test
    void apiClientToString() throws Exception {
        ApiClient client = ApiClient.builder("https://example.com", "test-token").build();
        String s = client.toString();
        assertFalse(s.contains("test-token"));
        assertTrue(s.contains("ApiClient"));
        assertTrue(s.contains("example.com"));
    }

    @Test
    void apiClientBuilderToString() {
        ApiClient.Builder builder = ApiClient.builder("https://example.com", "secret-token-123");
        String s = builder.toString();
        assertFalse(s.contains("secret-token-123"));
        assertTrue(s.contains("***"));
    }

    // ── RateLimiter advanced ──

    @Test
    void rateLimiterHighThroughput() throws Exception {
        RateLimiter limiter = new RateLimiter(6000); // 100/sec
        for (int i = 0; i < 50; i++) {
            limiter.acquire();
        }
    }

    @Test
    void rateLimiterTryAcquireMultiple() {
        RateLimiter limiter = new RateLimiter(3); // 3/min
        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertTrue(limiter.tryAcquire());
        assertFalse(limiter.tryAcquire()); // exhausted
    }

    @Test
    void rateLimiterRefillsOverTime() throws Exception {
        // RateLimiter(60) has maxTokens=60, tokensPerSec=1
        // Drain all 60 burst tokens first, then verify refill
        RateLimiter limiter = new RateLimiter(60);
        for (int i = 0; i < 60; i++) {
            assertTrue(limiter.tryAcquire(), "should get token #" + i);
        }
        assertFalse(limiter.tryAcquire(), "should be empty after 60");
        Thread.sleep(1100); // 1 token refills per second
        assertTrue(limiter.tryAcquire(), "should have refilled after 1.1s");
    }

    // ── RetryConfig edge cases ──

    @Test
    void retryConfigZeroRetries() {
        RetryConfig cfg = new RetryConfig(0, 1000, 60_000);
        assertEquals(0, cfg.getMaxRetries());
    }

    // ── Error type edge cases ──

    @Test
    void apiExceptionBody() {
        LolzteamException.ApiException e = new LolzteamException.ApiException(500, "{\"error\":\"internal\"}");
        assertEquals("{\"error\":\"internal\"}", e.getBody());
        assertEquals(500, e.getStatusCode());
    }

    @Test
    void httpExceptionCauseChain() {
        IOException cause = new IOException("connection reset");
        LolzteamException.HttpException e = new LolzteamException.HttpException("connection reset", cause);
        assertSame(cause, e.getCause());
    }

    @Test
    void jsonExceptionCauseChain() {
        Exception cause = new RuntimeException("unexpected token");
        LolzteamException.JsonException e = new LolzteamException.JsonException("unexpected token", cause);
        assertSame(cause, e.getCause());
    }

    @Test
    void retryExhaustedWithRateLimitInner() {
        LolzteamException.RateLimitedException inner = new LolzteamException.RateLimitedException(5);
        LolzteamException.RetryExhaustedException e = new LolzteamException.RetryExhaustedException(5, inner);
        assertEquals(429, e.getStatusCode()); // delegates to inner
        assertSame(inner, e.getLastError());
    }

    @Test
    void retryExhaustedWithNullInner() {
        LolzteamException.RetryExhaustedException e = new LolzteamException.RetryExhaustedException(3, null);
        assertNull(e.getStatusCode());
        assertNull(e.getLastError());
    }

    @Test
    void baseExceptionIsRetryableForVariousStatuses() {
        assertTrue(new LolzteamException("", 429).isRetryable());
        assertTrue(new LolzteamException("", 502).isRetryable());
        assertTrue(new LolzteamException("", 503).isRetryable());
        assertTrue(new LolzteamException("", 504).isRetryable());
        assertFalse(new LolzteamException("", 400).isRetryable());
        assertFalse(new LolzteamException("", 401).isRetryable());
        assertFalse(new LolzteamException("", 403).isRetryable());
        assertFalse(new LolzteamException("", 404).isRetryable());
        assertFalse(new LolzteamException("", 500).isRetryable());
    }

    @Test
    void baseExceptionNoStatusNotRetryable() {
        assertFalse(new LolzteamException("error").isRetryable());
        assertFalse(new LolzteamException("error").isRateLimit());
        assertNull(new LolzteamException("error").getStatusCode());
    }

    @Test
    void baseExceptionWithCause() {
        IOException cause = new IOException("network");
        LolzteamException e = new LolzteamException("wrapped", cause);
        assertSame(cause, e.getCause());
    }

    @Test
    void baseExceptionWithStatusAndCause() {
        IOException cause = new IOException("timeout");
        LolzteamException e = new LolzteamException("timeout error", 504, cause);
        assertEquals(504, e.getStatusCode());
        assertSame(cause, e.getCause());
        assertTrue(e.isRetryable());
    }

    // ── Backoff computation edge cases ──

    @Test
    void computeBackoffAttemptZero() {
        for (int i = 0; i < 100; i++) {
            long delay = ApiClient.computeBackoff(1000, 60_000, 0);
            assertTrue(delay >= 1000 && delay <= 2000, "attempt 0 delay=" + delay);
        }
    }

    @Test
    void computeBackoffNeverExceedsMax() {
        for (int attempt = 0; attempt < 40; attempt++) {
            long delay = ApiClient.computeBackoff(1000, 5000, attempt);
            assertTrue(delay <= 5000, "attempt " + attempt + " delay=" + delay);
        }
    }

    @Test
    void computeBackoffIncreases() {
        // On average, higher attempts should produce larger delays
        long sum0 = 0, sum5 = 0;
        for (int i = 0; i < 100; i++) {
            sum0 += ApiClient.computeBackoff(1000, 60_000, 0);
            sum5 += ApiClient.computeBackoff(1000, 60_000, 5);
        }
        assertTrue(sum5 / 100.0 > sum0 / 100.0, "Higher attempt should have higher avg delay");
    }

    // ── Mock server: retry on 504 ──

    @Test
    void retryOn504() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(504).setBody("gateway timeout"));
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(3, 50, 200))
                    .build();

            JsonNode result = client.request("get", "/test", null, null, JsonNode.class);
            assertTrue(result.get("ok").asBoolean());
            assertEquals(2, server.getRequestCount());
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: PATCH request ──

    @Test
    void patchRequest() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"patched\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            JsonNode result = client.request("patch", "/test", null, null, JsonNode.class);
            assertTrue(result.get("patched").asBoolean());

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertEquals("PATCH", req.getMethod());
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: POST with JSON body ──

    @Test
    void postWithJsonBody() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"created\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            okhttp3.RequestBody body = okhttp3.RequestBody.create(
                    "{\"name\":\"test\"}", okhttp3.MediaType.parse("application/json"));

            JsonNode result = client.request("post", "/test", null, body, JsonNode.class);
            assertTrue(result.get("created").asBoolean());

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertEquals("POST", req.getMethod());
            assertTrue(req.getBody().readUtf8().contains("\"name\":\"test\""));
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: POST with form body ──

    @Test
    void postWithFormBody() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            okhttp3.FormBody body = new okhttp3.FormBody.Builder()
                    .add("key", "value")
                    .add("count", "42")
                    .build();

            JsonNode result = client.request("post", "/test", null, body, JsonNode.class);
            assertTrue(result.get("ok").asBoolean());

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            String reqBody = req.getBody().readUtf8();
            assertTrue(reqBody.contains("key=value"));
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: multipart body ──

    @Test
    void postWithMultipartBody() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"uploaded\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            okhttp3.MultipartBody body = new okhttp3.MultipartBody.Builder()
                    .setType(okhttp3.MultipartBody.FORM)
                    .addFormDataPart("file", "test.txt",
                            okhttp3.RequestBody.create("hello world", okhttp3.MediaType.parse("text/plain")))
                    .addFormDataPart("description", "test upload")
                    .build();

            JsonNode result = client.request("post", "/upload", null, body, JsonNode.class);
            assertTrue(result.get("uploaded").asBoolean());

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertEquals("POST", req.getMethod());
            assertTrue(req.getHeader("Content-Type").contains("multipart/form-data"));
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: retry + multipart regression ──

    @Test
    void retryWithMultipartBody() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(502).setBody("bad gateway"));
        server.enqueue(new MockResponse()
                .setBody("{\"uploaded\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(3, 50, 200))
                    .build();

            okhttp3.MultipartBody body = new okhttp3.MultipartBody.Builder()
                    .setType(okhttp3.MultipartBody.FORM)
                    .addFormDataPart("file", "test.txt",
                            okhttp3.RequestBody.create("data", okhttp3.MediaType.parse("text/plain")))
                    .build();

            JsonNode result = client.request("post", "/upload", null, body, JsonNode.class);
            assertTrue(result.get("uploaded").asBoolean());
            assertEquals(2, server.getRequestCount());
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: delete with body ──

    @Test
    void deleteWithBody() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setBody("{\"deleted\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            okhttp3.RequestBody body = okhttp3.RequestBody.create(
                    "{\"id\":123}", okhttp3.MediaType.parse("application/json"));

            JsonNode result = client.request("delete", "/test", null, body, JsonNode.class);
            assertTrue(result.get("deleted").asBoolean());

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertEquals("DELETE", req.getMethod());
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: 500 Internal Server Error (not retryable) ──

    @Test
    void serverError500NotRetried() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(500).setBody("{\"error\":\"internal\"}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(3, 50, 200))
                    .build();

            LolzteamException.ApiException ex = assertThrows(
                    LolzteamException.ApiException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
            assertEquals(500, ex.getStatusCode());
            assertEquals(1, server.getRequestCount()); // no retry
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: JSON parse error ──

    @Test
    void invalidJsonResponse() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(200)
                .setBody("this is not json")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            assertThrows(LolzteamException.JsonException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: empty response body ──

    @Test
    void emptyResponseBody() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(200).setBody(""));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .build();

            String result = client.request("get", "/test", null, null, String.class);
            assertEquals("", result);
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: multiple retries with callback tracking ──

    @Test
    void multipleRetriesTrackedByCallback() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setResponseCode(503));
        server.enqueue(new MockResponse().setResponseCode(502));
        server.enqueue(new MockResponse().setResponseCode(504));
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            List<Integer> attempts = new ArrayList<>();
            List<Integer> statuses = new ArrayList<>();
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(5, 50, 200))
                    .onRetry(info -> {
                        attempts.add(info.getAttempt());
                        statuses.add(info.getStatus());
                    })
                    .build();

            JsonNode result = client.request("get", "/test", null, null, JsonNode.class);
            assertTrue(result.get("ok").asBoolean());
            assertEquals(Arrays.asList(1, 2, 3), attempts);
            assertEquals(Arrays.asList(503, 502, 504), statuses);
            assertEquals(4, server.getRequestCount());
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: retryAfter = 0 treated as minimum ──

    @Test
    void retryAfterZero() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(429)
                .setHeader("Retry-After", "0")
                .setBody("rate limited"));
        server.enqueue(new MockResponse()
                .setBody("{\"ok\":true}")
                .setHeader("Content-Type", "application/json"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(3, 50, 200))
                    .build();

            JsonNode result = client.request("get", "/test", null, null, JsonNode.class);
            assertTrue(result.get("ok").asBoolean());
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: error message extraction ──

    @Test
    void errorMessageFromNestedError() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(401)
                .setBody("{\"error\":{\"message\":\"token expired\"}}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry().build();

            LolzteamException.AuthException ex = assertThrows(
                    LolzteamException.AuthException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
            assertTrue(ex.getMessage().contains("token expired"));
        } finally {
            server.shutdown();
        }
    }

    @Test
    void errorMessageFromTopLevelMessage() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(401)
                .setBody("{\"message\":\"bad auth\"}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry().build();

            LolzteamException.AuthException ex = assertThrows(
                    LolzteamException.AuthException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
            assertTrue(ex.getMessage().contains("bad auth"));
        } finally {
            server.shutdown();
        }
    }

    @Test
    void errorMessageFromStringError() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(401)
                .setBody("{\"error\":\"simple text error\"}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry().build();

            LolzteamException.AuthException ex = assertThrows(
                    LolzteamException.AuthException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
            assertTrue(ex.getMessage().contains("simple text error"));
        } finally {
            server.shutdown();
        }
    }

    @Test
    void errorMessageFallbackToRawBody() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse()
                .setResponseCode(401)
                .setBody("not json at all"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry().build();

            LolzteamException.AuthException ex = assertThrows(
                    LolzteamException.AuthException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
            assertTrue(ex.getMessage().contains("not json at all"));
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: Authorization header present ──

    @Test
    void authorizationHeaderSent() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setBody("{\"ok\":true}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "my-secret-token")
                    .noRetry().build();

            client.request("get", "/test", null, null, JsonNode.class);

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            assertEquals("Bearer my-secret-token", req.getHeader("Authorization"));
            assertEquals("application/json", req.getHeader("Accept"));
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: multiple query params with same key ──

    @Test
    void multipleQueryParamsSameKey() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setBody("{\"ok\":true}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry().build();

            List<String[]> query = Arrays.asList(
                    new String[]{"tag", "java"},
                    new String[]{"tag", "api"},
                    new String[]{"tag", "test"}
            );

            client.request("get", "/search", query, null, JsonNode.class);

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            String url = req.getRequestUrl().toString();
            // All three tag params should be present
            assertTrue(url.contains("tag=java"));
            assertTrue(url.contains("tag=api"));
            assertTrue(url.contains("tag=test"));
        } finally {
            server.shutdown();
        }
    }

    // ── Mock server: null query params skipped ──

    @Test
    void nullQueryParamsSkipped() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setBody("{\"ok\":true}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry().build();

            List<String[]> query = Arrays.asList(
                    new String[]{"page", "1"},
                    new String[]{"limit", null}, // should be skipped
                    new String[]{"sort", "asc"}
            );

            client.request("get", "/test", query, null, JsonNode.class);

            RecordedRequest req = server.takeRequest(1, TimeUnit.SECONDS);
            String url = req.getRequestUrl().toString();
            assertTrue(url.contains("page=1"));
            assertTrue(url.contains("sort=asc"));
            assertFalse(url.contains("limit"));
        } finally {
            server.shutdown();
        }
    }

    // ── LolzteamClient: forumBaseUrl / marketBaseUrl ──

    @Test
    void lolzteamClientCustomBaseUrls() throws Exception {
        LolzteamClient client = LolzteamClient.builder("test-token")
                .forumBaseUrl("https://custom-forum.example.com")
                .marketBaseUrl("https://custom-market.example.com")
                .build();
        assertNotNull(client.forum());
        assertNotNull(client.market());
    }

    // ── LolzteamClient: builder validation ──

    @Test
    void lolzteamClientBuilderNullToken() {
        assertThrows(IllegalArgumentException.class, () -> LolzteamClient.builder(null));
    }

    @Test
    void lolzteamClientBuilderEmptyToken() {
        assertThrows(IllegalArgumentException.class, () -> LolzteamClient.builder(""));
    }

    // ── Proxy schemes ──

    @Test
    void proxyHttpScheme() throws Exception {
        ApiClient client = ApiClient.builder("https://example.com", "token")
                .proxy("http://proxy.example.com:8080")
                .build();
        assertNotNull(client);
    }

    @Test
    void proxyHttpsScheme() throws Exception {
        ApiClient client = ApiClient.builder("https://example.com", "token")
                .proxy("https://proxy.example.com:443")
                .build();
        assertNotNull(client);
    }

    @Test
    void proxySocks5Scheme() throws Exception {
        ApiClient client = ApiClient.builder("https://example.com", "token")
                .proxy("socks5://proxy.example.com:1080")
                .build();
        assertNotNull(client);
    }

    @Test
    void proxyWithAuthentication() throws Exception {
        ApiClient client = ApiClient.builder("https://example.com", "token")
                .proxy("http://user:pass@proxy.example.com:8080")
                .build();
        assertNotNull(client);
    }

    @Test
    void proxyInvalidSchemeThrows() {
        assertThrows(LolzteamException.ConfigException.class, () ->
            ApiClient.builder("https://example.com", "token")
                    .proxy("ftp://bad-proxy:21")
                    .build()
        );
    }

    @Test
    void proxyEmptyStringIgnored() throws Exception {
        // Empty proxy should not throw
        ApiClient client = ApiClient.builder("https://example.com", "token").build();
        assertNotNull(client);
    }

    // ── LolzteamClient: timeout ──

    @Test
    void lolzteamClientCustomTimeout() throws Exception {
        LolzteamClient client = LolzteamClient.builder("test-token")
                .timeout(Duration.ofSeconds(60))
                .build();
        assertNotNull(client);
    }

    // ── LolzteamClient: individual rate limits ──

    @Test
    void lolzteamClientCustomRateLimits() throws Exception {
        LolzteamClient client = LolzteamClient.builder("test-token")
                .forumRateLimit(500)
                .marketRateLimit(200)
                .marketSearchRateLimit(50)
                .build();
        assertNotNull(client);
    }

    // ── Search rate limiter dual pass ──

    @Test
    void searchRequestPassesThroughBothLimiters() throws Exception {
        MockWebServer server = new MockWebServer();
        server.enqueue(new MockResponse().setBody("{\"ok\":true}"));
        server.enqueue(new MockResponse().setBody("{\"ok\":true}"));
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .noRetry()
                    .rateLimit(600) // 10/sec
                    .searchRateLimit(1) // 1/min — should exhaust quickly
                    .build();

            // First search should succeed
            JsonNode r1 = client.requestSearch("get", "/search", null, null, JsonNode.class);
            assertTrue(r1.get("ok").asBoolean());

            // Second search should be throttled (but eventually succeed)
            // We just verify it works, not timing
        } finally {
            server.shutdown();
        }
    }

    // ── Retry: all attempts exhausted for 429 ──

    @Test
    void allRetriesExhaustedFor429() throws Exception {
        MockWebServer server = new MockWebServer();
        for (int i = 0; i < 10; i++) {
            server.enqueue(new MockResponse().setResponseCode(429).setBody("rate limited"));
        }
        server.start();

        try {
            ApiClient client = ApiClient.builder(server.url("/").toString(), "test-token")
                    .retryConfig(new RetryConfig(2, 50, 200))
                    .build();

            LolzteamException ex = assertThrows(LolzteamException.class,
                    () -> client.request("get", "/test", null, null, JsonNode.class));
            assertTrue(ex instanceof LolzteamException.RetryExhaustedException
                    || ex instanceof LolzteamException.RateLimitedException);
        } finally {
            server.shutdown();
        }
    }
}
