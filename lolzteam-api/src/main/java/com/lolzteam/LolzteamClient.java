package com.lolzteam;

import com.lolzteam.forum.ForumApi;
import com.lolzteam.market.MarketApi;

import java.time.Duration;
import java.util.function.Consumer;

/**
 * Main client for LOLZTEAM Forum &amp; Market API.
 *
 * <h2>Quick Start</h2>
 * <pre>{@code
 * LolzteamClient client = LolzteamClient.create("YOUR_TOKEN");
 *
 * // Forum API
 * JsonNode user = client.forum().usersGet(1, null);
 *
 * // Market API
 * JsonNode items = client.market().categoryList(null);
 * }</pre>
 *
 * <h2>Configuration</h2>
 * <pre>{@code
 * LolzteamClient client = LolzteamClient.builder("YOUR_TOKEN")
 *     .forumProxy("socks5://127.0.0.1:1080")
 *     .marketProxy("http://user:pass@proxy.example.com:8080")
 *     .maxRetries(5)
 *     .build();
 * }</pre>
 */
public class LolzteamClient {

    public static final String FORUM_BASE_URL = "https://prod-api.lolz.live";
    public static final String MARKET_BASE_URL = "https://prod-api.lzt.market";

    /** Default Forum rate limit: 300 requests per minute. */
    public static final int FORUM_RATE_LIMIT = 300;
    /** Default Market rate limit: 120 requests per minute. */
    public static final int MARKET_RATE_LIMIT = 120;
    /** Default Market search rate limit: 20 requests per minute. */
    public static final int MARKET_SEARCH_RATE_LIMIT = 20;

    private final ForumApi forumApi;
    private final MarketApi marketApi;

    LolzteamClient(ApiClient forumClient, ApiClient marketClient) {
        this.forumApi = new ForumApi(forumClient);
        this.marketApi = new MarketApi(marketClient);
    }

    /**
     * Create a new client with default configuration.
     * <p>
     * Defaults: 5 retries, 1s base delay, 60s max delay, 30s timeout,
     * Forum: 300 req/min, Market: 120 req/min + 20 search/min.
     */
    public static LolzteamClient create(String token) throws LolzteamException.ConfigException {
        return builder(token).build();
    }

    /** Create a builder for custom configuration. */
    public static Builder builder(String token) {
        return new Builder(token);
    }

    /** Access the Forum API. */
    public ForumApi forum() {
        return forumApi;
    }

    /** Access the Market API. */
    public MarketApi market() {
        return marketApi;
    }

    /**
     * Redact a token for safe display in logs/debug output.
     * Shows the first 4 and last 4 characters, replacing the middle with "***".
     */
    static String redactToken(String token) {
        if (token == null) return "null";
        if (token.length() <= 8) return "***";
        return token.substring(0, 4) + "***" + token.substring(token.length() - 4);
    }

    @Override
    public String toString() {
        return "LolzteamClient{forum=" + FORUM_BASE_URL + ", market=" + MARKET_BASE_URL + "}";
    }

    // ── Builder ──

    public static class Builder {
        private final String token;
        private String forumBase = FORUM_BASE_URL;
        private String marketBase = MARKET_BASE_URL;
        private String forumProxy;
        private String marketProxy;
        private int maxRetries = 5;
        private long baseDelayMs = 1000;
        private long maxDelayMs = 60_000;
        private Duration timeout = Duration.ofSeconds(30);
        private Integer forumRateLimit;
        private Integer marketRateLimit;
        private Integer marketSearchRateLimit;
        private Consumer<RetryInfo> onRetry;

        public Builder(String token) {
            if (token == null || token.isEmpty()) {
                throw new IllegalArgumentException("token must not be null or empty");
            }
            this.token = token;
        }

        /** Set a separate proxy for the Forum API. */
        public Builder forumProxy(String proxy) {
            this.forumProxy = proxy;
            return this;
        }

        /** Set a separate proxy for the Market API. */
        public Builder marketProxy(String proxy) {
            this.marketProxy = proxy;
            return this;
        }

        /** Set the same proxy for both Forum and Market APIs. */
        public Builder proxy(String proxy) {
            this.forumProxy = proxy;
            this.marketProxy = proxy;
            return this;
        }

        /** Set the maximum number of retries for transient errors. */
        public Builder maxRetries(int n) {
            this.maxRetries = n;
            return this;
        }

        /** Set the base delay for exponential backoff (in milliseconds). */
        public Builder baseDelayMs(long ms) {
            this.baseDelayMs = ms;
            return this;
        }

        /** Set the maximum delay for exponential backoff (in milliseconds). */
        public Builder maxDelayMs(long ms) {
            this.maxDelayMs = ms;
            return this;
        }

        /** Set the request timeout. */
        public Builder timeout(Duration timeout) {
            this.timeout = timeout;
            return this;
        }

        /** Set the Forum API base URL. */
        public Builder forumBaseUrl(String url) {
            this.forumBase = url;
            return this;
        }

        /** Set the Market API base URL. */
        public Builder marketBaseUrl(String url) {
            this.marketBase = url;
            return this;
        }

        /** Override the Forum rate limit (requests per minute). Defaults to 300. */
        public Builder forumRateLimit(int rpm) {
            this.forumRateLimit = rpm;
            return this;
        }

        /** Override the Market rate limit (requests per minute). Defaults to 120. */
        public Builder marketRateLimit(int rpm) {
            this.marketRateLimit = rpm;
            return this;
        }

        /** Override the Market search rate limit (requests per minute). Defaults to 20. */
        public Builder marketSearchRateLimit(int rpm) {
            this.marketSearchRateLimit = rpm;
            return this;
        }

        /** Disable rate limiting entirely. */
        public Builder noRateLimit() {
            this.forumRateLimit = 0;
            this.marketRateLimit = 0;
            this.marketSearchRateLimit = 0;
            return this;
        }

        /** Set the on_retry callback, invoked before each retry attempt. */
        public Builder onRetry(Consumer<RetryInfo> cb) {
            this.onRetry = cb;
            return this;
        }

        public LolzteamClient build() throws LolzteamException.ConfigException {
            RetryConfig retryConfig = new RetryConfig(maxRetries, baseDelayMs, maxDelayMs);

            ApiClient forumClient = makeClient(forumBase, token, forumProxy, retryConfig, timeout,
                    forumRateLimit != null ? forumRateLimit : FORUM_RATE_LIMIT,
                    null, onRetry);

            ApiClient marketClient = makeClient(marketBase, token, marketProxy, retryConfig, timeout,
                    marketRateLimit != null ? marketRateLimit : MARKET_RATE_LIMIT,
                    marketSearchRateLimit != null ? marketSearchRateLimit : MARKET_SEARCH_RATE_LIMIT,
                    onRetry);

            return new LolzteamClient(forumClient, marketClient);
        }

        @Override
        public String toString() {
            return "LolzteamClient.Builder{token=" + redactToken(token)
                    + ", forumBase=" + forumBase
                    + ", marketBase=" + marketBase + "}";
        }

        private static ApiClient makeClient(String baseUrl, String token, String proxy,
                                            RetryConfig retryConfig, Duration timeout,
                                            int rateLimitRpm, Integer searchRateLimitRpm,
                                            Consumer<RetryInfo> onRetry) throws LolzteamException.ConfigException {
            ApiClient.Builder b = ApiClient.builder(baseUrl, token)
                    .retryConfig(retryConfig)
                    .timeout(timeout);

            if (proxy != null && !proxy.isEmpty()) {
                b.proxy(proxy);
            }
            if (rateLimitRpm > 0) {
                b.rateLimit(rateLimitRpm);
            }
            if (searchRateLimitRpm != null && searchRateLimitRpm > 0) {
                b.searchRateLimit(searchRateLimitRpm);
            }
            if (onRetry != null) {
                b.onRetry(onRetry);
            }
            return b.build();
        }
    }
}
