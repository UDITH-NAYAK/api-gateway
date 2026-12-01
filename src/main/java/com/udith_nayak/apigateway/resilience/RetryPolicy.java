package com.udith_nayak.apigateway.resilience;

public record RetryPolicy(
        int maxAttempts,
        int backoffMs,
        int budgetPercent
) {
}
