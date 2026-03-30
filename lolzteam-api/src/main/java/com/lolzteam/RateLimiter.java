package com.lolzteam;

/**
 * A token-bucket rate limiter.
 * <p>
 * Allows up to {@code requestsPerMinute} requests per minute with burst capacity
 * equal to the per-minute limit. Uses continuous refill based on elapsed time.
 */
public class RateLimiter {

    private final double tokensPerSec;
    private final double maxTokens;
    private double tokens;
    private long lastRefillNanos;

    public RateLimiter(int requestsPerMinute) {
        this.maxTokens = requestsPerMinute;
        this.tokensPerSec = requestsPerMinute / 60.0;
        this.tokens = maxTokens;
        this.lastRefillNanos = System.nanoTime();
    }

    /**
     * Wait until a token is available, then consume it.
     * Thread-safe via synchronized.
     */
    public synchronized void acquire() throws InterruptedException {
        while (true) {
            refill();
            if (tokens >= 1.0) {
                tokens -= 1.0;
                return;
            }
            double deficit = 1.0 - tokens;
            long waitMs = (long) Math.ceil(deficit / tokensPerSec * 1000.0);
            if (waitMs > 0) {
                wait(waitMs);
            }
        }
    }

    /**
     * Try to acquire a token without waiting.
     * @return true if a token was available and consumed.
     */
    public synchronized boolean tryAcquire() {
        refill();
        if (tokens >= 1.0) {
            tokens -= 1.0;
            return true;
        }
        return false;
    }

    private void refill() {
        long now = System.nanoTime();
        double elapsed = (now - lastRefillNanos) / 1_000_000_000.0;
        tokens = Math.min(tokens + elapsed * tokensPerSec, maxTokens);
        lastRefillNanos = now;
    }
}
