package com.lolzteam;

/**
 * Base exception for all LOLZTEAM API errors.
 */
public class LolzteamException extends Exception {

    private final Integer statusCode;

    public LolzteamException(String message) {
        super(message);
        this.statusCode = null;
    }

    public LolzteamException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = null;
    }

    public LolzteamException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

    public LolzteamException(String message, int statusCode, Throwable cause) {
        super(message, cause);
        this.statusCode = statusCode;
    }

    /**
     * Returns the HTTP status code, or null if not applicable.
     */
    public Integer getStatusCode() {
        return statusCode;
    }

    /**
     * Returns true if this error is retryable (429/502/503/504 or transient network).
     */
    public boolean isRetryable() {
        if (statusCode == null) return false;
        return statusCode == 429 || statusCode == 502 || statusCode == 503 || statusCode == 504;
    }

    /**
     * Returns true if this is a rate limit error (429).
     */
    public boolean isRateLimit() {
        return statusCode != null && statusCode == 429;
    }

    /**
     * Returns true if this is an authentication error (401).
     */
    public boolean isAuth() {
        return this instanceof AuthException;
    }

    /**
     * Returns true if this is a not found error (404).
     */
    public boolean isNotFound() {
        return this instanceof NotFoundException;
    }

    // ── Subclasses ──

    /**
     * HTTP transport or network error.
     */
    public static class HttpException extends LolzteamException {
        public HttpException(String message, Throwable cause) {
            super("HTTP error: " + message, cause);
        }
    }

    /**
     * JSON parsing error.
     */
    public static class JsonException extends LolzteamException {
        public JsonException(String message, Throwable cause) {
            super("JSON error: " + message, cause);
        }
    }

    /**
     * Generic API error with status code and body.
     */
    public static class ApiException extends LolzteamException {
        private final String body;

        public ApiException(int statusCode, String body) {
            super("API error " + statusCode + ": " + body, statusCode);
            this.body = body;
        }

        public String getBody() {
            return body;
        }

        @Override
        public boolean isRetryable() {
            Integer code = getStatusCode();
            return code != null && (code == 429 || code == 502 || code == 503 || code == 504);
        }
    }

    /**
     * 401 Unauthorized.
     */
    public static class AuthException extends LolzteamException {
        public AuthException(String message) {
            super("auth error: " + message, 401);
        }
    }

    /**
     * 403 Forbidden.
     */
    public static class ForbiddenException extends LolzteamException {
        public ForbiddenException(String message) {
            super("forbidden: " + message, 403);
        }
    }

    /**
     * 404 Not Found.
     */
    public static class NotFoundException extends LolzteamException {
        public NotFoundException(String message) {
            super("not found: " + message, 404);
        }
    }

    /**
     * 429 Rate Limited.
     */
    public static class RateLimitedException extends LolzteamException {
        private final int attempts;

        public RateLimitedException(int attempts) {
            super("rate limited after " + attempts + " attempts", 429);
            this.attempts = attempts;
        }

        public int getAttempts() {
            return attempts;
        }

        @Override
        public boolean isRetryable() {
            return true;
        }
    }

    /**
     * All retry attempts exhausted.
     */
    public static class RetryExhaustedException extends LolzteamException {
        private final int attempts;
        private final LolzteamException lastError;

        public RetryExhaustedException(int attempts, LolzteamException lastError) {
            super("retry exhausted after " + attempts + " attempts", lastError);
            this.attempts = attempts;
            this.lastError = lastError;
        }

        public int getAttempts() {
            return attempts;
        }

        public LolzteamException getLastError() {
            return lastError;
        }

        @Override
        public Integer getStatusCode() {
            return lastError != null ? lastError.getStatusCode() : null;
        }
    }

    /**
     * Configuration error (invalid proxy URL, etc.).
     */
    public static class ConfigException extends LolzteamException {
        public ConfigException(String message) {
            super("configuration error: " + message);
        }
    }
}
