package com.udith_nayak.apigateway.route;

public record TimeoutPolicy(
    int connectMs,
    int responseMs
) {
}
