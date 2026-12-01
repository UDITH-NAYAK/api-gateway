package com.udith_nayak.apigateway.ratelimit;

public record RateLimitPolicy(
        int capacity,
        int refillPerSec,
        String key,
        String onRedisFailure
) {
}
