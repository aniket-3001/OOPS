import java.util.function.LongSupplier;

/** Token bucket rate limiter. The clock is injected so the class can be tested without sleeping. */
public class TokenBucket {
    private final long capacity;
    private final double refillPerMillis;
    private final LongSupplier clockMillis;
    private double tokens;
    private long lastRefill;

    public TokenBucket(long capacity, double tokensPerSecond, LongSupplier clockMillis) {
        this.capacity = capacity;
        this.refillPerMillis = tokensPerSecond / 1000.0;
        this.clockMillis = clockMillis;
        this.tokens = capacity;
        this.lastRefill = clockMillis.getAsLong();
    }

    /** @return true if the request is allowed (a token was available) */
    public synchronized boolean tryAcquire() {
        long now = clockMillis.getAsLong();
        tokens = Math.min(capacity, tokens + (now - lastRefill) * refillPerMillis);
        lastRefill = now;
        if (tokens >= 1) { tokens -= 1; return true; }
        return false;
    }

    public static void main(String[] args) {
        long[] now = {0};                                  // a fake clock we control
        TokenBucket b = new TokenBucket(3, 1.0, () -> now[0]);   // burst of 3, refills 1 token per second
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < 5; i++) out.append(b.tryAcquire() ? "Y" : "N");   // YYYNN : burst then rejected
        System.out.println(out);
        now[0] += 1000; System.out.println(b.tryAcquire() + " " + b.tryAcquire());   // true false
        now[0] += 10_000; out.setLength(0);
        for (int i = 0; i < 5; i++) out.append(b.tryAcquire() ? "Y" : "N");   // capped at 3 tokens: YYYNN
        System.out.println(out);
    }
}
