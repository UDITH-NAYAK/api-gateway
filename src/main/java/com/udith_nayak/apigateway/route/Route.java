package com.udith_nayak.apigateway.route;

import com.udith_nayak.apigateway.auth.AuthPolicy;
import com.udith_nayak.apigateway.loadbalance.HealthPolicy;
import com.udith_nayak.apigateway.ratelimit.RateLimitPolicy;
import com.udith_nayak.apigateway.resilience.BreakerPolicy;
import com.udith_nayak.apigateway.resilience.BulkHead;
import com.udith_nayak.apigateway.resilience.RetryPolicy;
import java.util.List;

public record Route(
        String id,
        Match match,
        boolean stripPrefix,
        List<Target> targets,
        String balancer,
        AuthPolicy auth,
        RateLimitPolicy rateLimit,
        TimeoutPolicy timeout,
        RetryPolicy retry,
        BreakerPolicy circuitBreaker,
        BulkHead bulkHead,
        HealthPolicy healthCheck

) {
}

