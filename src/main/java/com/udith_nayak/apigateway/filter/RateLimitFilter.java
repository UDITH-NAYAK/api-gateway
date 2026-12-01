package com.udith_nayak.apigateway.filter;

import com.udith_nayak.apigateway.constants.FilterOrder;
import com.udith_nayak.apigateway.core.FilterChain;
import com.udith_nayak.apigateway.core.GatewayContext;
import com.udith_nayak.apigateway.core.GatewayFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class RateLimitFilter implements GatewayFilter {
    @Override
    public int order() {
        return FilterOrder.RATE_LIMIT;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayContext gatewayContext, FilterChain chain) {
        return null;
    }
}
