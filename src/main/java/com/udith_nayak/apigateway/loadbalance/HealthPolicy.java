package com.udith_nayak.apigateway.loadbalance;

import java.net.URI;

public record HealthPolicy(
        URI path,
        int intervalMs,
        int failThreshold,
        int successThreshold
) {
}
