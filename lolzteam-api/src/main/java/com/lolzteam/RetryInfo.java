package com.lolzteam;

/**
 * Information passed to the on-retry callback on each retry attempt.
 */
public class RetryInfo {
    /** The retry attempt number (1-based). */
    private final int attempt;
    /** The delay in milliseconds before this retry. */
    private final long delayMs;
    /** The HTTP method of the request. */
    private final String method;
    /** The URL path of the request. */
    private final String path;
    /** The status code that caused the retry, if available. */
    private final Integer status;

    public RetryInfo(int attempt, long delayMs, String method, String path, Integer status) {
        this.attempt = attempt;
        this.delayMs = delayMs;
        this.method = method;
        this.path = path;
        this.status = status;
    }

    public int getAttempt() { return attempt; }
    public long getDelayMs() { return delayMs; }
    public String getMethod() { return method; }
    public String getPath() { return path; }
    public Integer getStatus() { return status; }

    @Override
    public String toString() {
        return "RetryInfo{attempt=" + attempt + ", delayMs=" + delayMs +
               ", method='" + method + "', path='" + path + "', status=" + status + '}';
    }
}
