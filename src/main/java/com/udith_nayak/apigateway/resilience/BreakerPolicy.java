package com.udith_nayak.apigateway.resilience;

public record BreakerPolicy(
        int failureRatePercent,
        int windowSize,
        int minCalls,
        int openMs,
        int halfOpenCalls
) {
}
