package com.udith_nayak.apigateway.core;

import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public interface GatewayFilter {
    int order();
    Mono<Void> filter(ServerWebExchange exchange,GatewayContext gatewayContext,FilterChain chain);
}
