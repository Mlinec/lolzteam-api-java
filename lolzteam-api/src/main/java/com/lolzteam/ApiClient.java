package com.lolzteam;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * Core API client. Handles authentication, rate limiting, retries, and proxy.
 */
public class ApiClient {

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private final OkHttpClient http;
    private final String baseUrl;
    private final RetryConfig retryConfig;
    private final RateLimiter rateLimiter;
    private final RateLimiter searchRateLimiter;
    private final Consumer<RetryInfo> onRetry;

    ApiClient(OkHttpClient http, String baseUrl, RetryConfig retryConfig,
              RateLimiter rateLimiter, RateLimiter searchRateLimiter,
              Consumer<RetryInfo> onRetry) {
        this.http = http;
        this.baseUrl = baseUrl;
        this.retryConfig = retryConfig;
        this.rateLimiter = rateLimiter;
        this.searchRateLimiter = searchRateLimiter;
        this.onRetry = onRetry;
    }

    @Override
    public String toString() {
        return "ApiClient{baseUrl=" + baseUrl + "}";
    }

    public static ObjectMapper getMapper() {
        return MAPPER;
    }

    public static Builder builder(String baseUrl, String token) {
        return new Builder(baseUrl, token);
    }

    // ── Request execution ──

    /**
     * Execute a request with auto-retry on 429/502/503/504 and transient network errors.
     */
    public <T> T request(String method, String path,
                         List<String[]> query, RequestBody body,
                         Class<T> responseType) throws LolzteamException {
        return requestInner(method, path, query, body, false, responseType);
    }

    /**
     * Execute a search request — applies both standard and search rate limits.
     */
    public <T> T requestSearch(String method, String path,
                               List<String[]> query, RequestBody body,
                               Class<T> responseType) throws LolzteamException {
        return requestInner(method, path, query, body, true, responseType);
    }

    private <T> T requestInner(String method, String path,
                               List<String[]> query, RequestBody body,
                               boolean isSearch, Class<T> responseType) throws LolzteamException {
        String url = path.startsWith("http") ? path
                : baseUrl.replaceAll("/+$", "") + "/" + path.replaceAll("^/+", "");

        int maxRetries = retryConfig != null ? retryConfig.getMaxRetries() : 0;
        long baseDelayMs = retryConfig != null ? retryConfig.getBaseDelayMs() : RetryConfig.DEFAULT_BASE_DELAY_MS;
        long maxDelayMs = retryConfig != null ? retryConfig.getMaxDelayMs() : RetryConfig.DEFAULT_MAX_DELAY_MS;

        LolzteamException lastError = null;

        for (int attempt = 0; attempt <= maxRetries; attempt++) {
            // Proactive rate limiting
            try {
                if (rateLimiter != null) rateLimiter.acquire();
                if (isSearch && searchRateLimiter != null) searchRateLimiter.acquire();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new LolzteamException("interrupted during rate limiting", e);
            }

            // Build URL with query params
            HttpUrl.Builder urlBuilder = HttpUrl.parse(url).newBuilder();
            if (query != null) {
                for (String[] pair : query) {
                    if (pair.length >= 2 && pair[1] != null) {
                        urlBuilder.addQueryParameter(pair[0], pair[1]);
                    }
                }
            }

            Request.Builder reqBuilder = new Request.Builder().url(urlBuilder.build());

            switch (method.toLowerCase()) {
                case "get":
                    reqBuilder.get();
                    break;
                case "post":
                    reqBuilder.post(body != null ? body : RequestBody.create("", null));
                    break;
                case "put":
                    reqBuilder.put(body != null ? body : RequestBody.create("", null));
                    break;
                case "delete":
                    if (body != null) {
                        reqBuilder.delete(body);
                    } else {
                        reqBuilder.delete();
                    }
                    break;
                case "patch":
                    reqBuilder.patch(body != null ? body : RequestBody.create("", null));
                    break;
                default:
                    throw new LolzteamException.ApiException(0, "unsupported HTTP method: " + method);
            }

            Response resp;
            try {
                resp = http.newCall(reqBuilder.build()).execute();
            } catch (IOException e) {
                if (attempt < maxRetries && isTransientError(e)) {
                    long delay = computeBackoff(baseDelayMs, maxDelayMs, attempt);
                    fireOnRetry(attempt + 1, delay, method, path, null);
                    sleep(delay);
                    lastError = new LolzteamException.HttpException(e.getMessage(), e);
                    continue;
                }
                if (attempt > 0) {
                    throw new LolzteamException.RetryExhaustedException(
                            attempt + 1, new LolzteamException.HttpException(e.getMessage(), e));
                }
                throw new LolzteamException.HttpException(e.getMessage(), e);
            }

            try {
                int statusCode = resp.code();

                if (isRetryableStatus(statusCode) && attempt < maxRetries) {
                    String retryAfter = resp.header("retry-after");
                    long delay = retryAfter != null ? parseRetryAfter(retryAfter)
                            : computeBackoff(baseDelayMs, maxDelayMs, attempt);
                    fireOnRetry(attempt + 1, delay, method, path, statusCode);
                    resp.close();
                    sleep(delay);
                    lastError = new LolzteamException.ApiException(statusCode, "");
                    continue;
                }

                String responseText = resp.body() != null ? resp.body().string() : "";
                resp.close();

                if (statusCode == 429) {
                    throw new LolzteamException.RetryExhaustedException(
                            attempt + 1, new LolzteamException.RateLimitedException(attempt + 1));
                }

                if (statusCode < 200 || statusCode >= 300) {
                    String message = extractErrorMessage(responseText);
                    LolzteamException err;
                    switch (statusCode) {
                        case 401:
                            err = new LolzteamException.AuthException(message);
                            break;
                        case 403:
                            err = new LolzteamException.ForbiddenException(message);
                            break;
                        case 404:
                            err = new LolzteamException.NotFoundException(message);
                            break;
                        default:
                            err = new LolzteamException.ApiException(statusCode, responseText);
                            break;
                    }
                    if (attempt > 0 && isRetryableStatus(statusCode)) {
                        throw new LolzteamException.RetryExhaustedException(attempt + 1, err);
                    }
                    throw err;
                }

                // Parse successful response
                try {
                    if (responseType == String.class) {
                        @SuppressWarnings("unchecked")
                        T result = (T) responseText;
                        return result;
                    }
                    if (responseType == JsonNode.class) {
                        @SuppressWarnings("unchecked")
                        T result = (T) MAPPER.readTree(responseText);
                        return result;
                    }
                    return MAPPER.readValue(responseText, responseType);
                } catch (JsonProcessingException e) {
                    throw new LolzteamException.JsonException(e.getMessage(), e);
                }
            } catch (IOException e) {
                resp.close();
                throw new LolzteamException.HttpException(e.getMessage(), e);
            }
        }

        // All retries exhausted
        throw new LolzteamException.RetryExhaustedException(
                maxRetries + 1,
                lastError != null ? lastError : new LolzteamException.RateLimitedException(maxRetries + 1));
    }

    // ── Helpers ──

    private static boolean isRetryableStatus(int status) {
        return status == 429 || status == 502 || status == 503 || status == 504;
    }

    private static boolean isTransientError(IOException e) {
        String msg = e.getMessage();
        if (msg == null) return false;
        String lower = msg.toLowerCase();
        return lower.contains("timeout") || lower.contains("connect") ||
               lower.contains("reset") || lower.contains("refused");
    }

    static long computeBackoff(long baseDelayMs, long maxDelayMs, int attempt) {
        long base = baseDelayMs * (1L << Math.min(attempt, 30));
        long jitter = ThreadLocalRandom.current().nextLong(Math.max(baseDelayMs, 1));
        return Math.min(base + jitter, maxDelayMs);
    }

    private static long parseRetryAfter(String value) {
        try {
            return Long.parseLong(value) * 1000;
        } catch (NumberFormatException ignored) {
        }
        // Try HTTP date format: "Sun, 06 Nov 1994 08:49:37 GMT"
        try {
            java.time.ZonedDateTime date = java.time.ZonedDateTime.parse(value,
                    java.time.format.DateTimeFormatter.RFC_1123_DATE_TIME);
            long delayMs = date.toInstant().toEpochMilli() - System.currentTimeMillis();
            if (delayMs > 0) return delayMs;
        } catch (Exception ignored) {
        }
        // Fallback to a reasonable default
        return 1000;
    }

    private static String extractErrorMessage(String body) {
        try {
            JsonNode node = MAPPER.readTree(body);
            JsonNode error = node.get("error");
            if (error != null) {
                JsonNode message = error.get("message");
                if (message != null && message.isTextual()) {
                    return message.asText();
                }
                if (error.isTextual()) {
                    return error.asText();
                }
            }
            JsonNode message = node.get("message");
            if (message != null && message.isTextual()) {
                return message.asText();
            }
        } catch (Exception ignored) {
        }
        return body;
    }

    private void fireOnRetry(int attempt, long delayMs, String method, String path, Integer status) {
        if (onRetry != null) {
            onRetry.accept(new RetryInfo(attempt, delayMs, method, path, status));
        }
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ── Builder ──

    public static class Builder {
        private final String baseUrl;
        private final String token;
        private String proxyUrl;
        private RetryConfig retryConfig = new RetryConfig();
        private Integer rateLimitRpm;
        private Integer searchRateLimitRpm;
        private Duration timeout = Duration.ofSeconds(30);
        private Consumer<RetryInfo> onRetry;

        public Builder(String baseUrl, String token) {
            this.baseUrl = baseUrl;
            this.token = token;
        }

        /** Set proxy URL (http, https, socks5). */
        public Builder proxy(String proxyUrl) {
            this.proxyUrl = proxyUrl;
            return this;
        }

        /** Set maximum number of retries. */
        public Builder maxRetries(int n) {
            this.retryConfig = new RetryConfig(n,
                    retryConfig.getBaseDelayMs(), retryConfig.getMaxDelayMs());
            return this;
        }

        /** Set the full retry configuration. */
        public Builder retryConfig(RetryConfig config) {
            this.retryConfig = config;
            return this;
        }

        /** Disable retries entirely. */
        public Builder noRetry() {
            this.retryConfig = null;
            return this;
        }

        /** Set request timeout. */
        public Builder timeout(Duration timeout) {
            this.timeout = timeout;
            return this;
        }

        /** Set the general rate limit (requests per minute). */
        public Builder rateLimit(int requestsPerMinute) {
            this.rateLimitRpm = requestsPerMinute;
            return this;
        }

        /** Set a separate rate limit for search endpoints (requests per minute). */
        public Builder searchRateLimit(int requestsPerMinute) {
            this.searchRateLimitRpm = requestsPerMinute;
            return this;
        }

        /** Set the on_retry callback, invoked before each retry attempt. */
        public Builder onRetry(Consumer<RetryInfo> cb) {
            this.onRetry = cb;
            return this;
        }

        public ApiClient build() throws LolzteamException.ConfigException {
            OkHttpClient.Builder httpBuilder = new OkHttpClient.Builder()
                    .connectTimeout(timeout)
                    .readTimeout(timeout)
                    .writeTimeout(timeout);

            // Auth header
            if (token != null && !token.isEmpty()) {
                httpBuilder.addInterceptor(chain -> {
                    Request original = chain.request();
                    Request request = original.newBuilder()
                            .header("Authorization", "Bearer " + token)
                            .header("Accept", "application/json")
                            .build();
                    return chain.proceed(request);
                });
            }

            // Proxy
            if (proxyUrl != null && !proxyUrl.isEmpty()) {
                try {
                    URL parsed = new URL(proxyUrl.replace("socks5://", "http://"));
                    String host = parsed.getHost();
                    int port = parsed.getPort();
                    if (host == null || host.isEmpty()) {
                        throw new LolzteamException.ConfigException("proxy URL has no host");
                    }
                    if (port == -1) port = 1080;

                    Proxy.Type type;
                    if (proxyUrl.startsWith("socks5://") || proxyUrl.startsWith("socks://")) {
                        type = Proxy.Type.SOCKS;
                    } else if (proxyUrl.startsWith("http://") || proxyUrl.startsWith("https://")) {
                        type = Proxy.Type.HTTP;
                    } else {
                        throw new LolzteamException.ConfigException("unsupported proxy scheme: " + proxyUrl);
                    }

                    httpBuilder.proxy(new Proxy(type, new InetSocketAddress(host, port)));

                    // Proxy auth
                    String userInfo = parsed.getUserInfo();
                    if (userInfo != null && !userInfo.isEmpty()) {
                        String[] parts = userInfo.split(":", 2);
                        String user = parts[0];
                        String pass = parts.length > 1 ? parts[1] : "";
                        httpBuilder.proxyAuthenticator((route, response) -> {
                            String credential = Credentials.basic(user, pass);
                            return response.request().newBuilder()
                                    .header("Proxy-Authorization", credential)
                                    .build();
                        });
                    }
                } catch (LolzteamException.ConfigException ce) {
                    throw ce;
                } catch (Exception e) {
                    throw new LolzteamException.ConfigException("invalid proxy URL: " + e.getMessage());
                }
            }

            RateLimiter rateLimiter = rateLimitRpm != null && rateLimitRpm > 0
                    ? new RateLimiter(rateLimitRpm) : null;
            RateLimiter searchRateLimiter = searchRateLimitRpm != null && searchRateLimitRpm > 0
                    ? new RateLimiter(searchRateLimitRpm) : null;

            return new ApiClient(httpBuilder.build(), baseUrl, retryConfig,
                    rateLimiter, searchRateLimiter, onRetry);
        }

        @Override
        public String toString() {
            return "ApiClient.Builder{baseUrl=" + baseUrl + ", token=" + LolzteamClient.redactToken(token) + "}";
        }
    }
}
