package com.udith_nayak.apigateway.core;

import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public interface FilterChain {
    Mono<Void>next(ServerWebExchange exchange);
}
