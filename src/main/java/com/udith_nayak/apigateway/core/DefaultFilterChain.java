package com.udith_nayak.apigateway.core;

import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

public final class DefaultFilterChain implements FilterChain {
    private final List<GatewayFilter> filters;
    private final int index;
    private final GatewayContext context;
    public DefaultFilterChain(List<GatewayFilter> filters, int index, GatewayContext context) {
        this.filters = filters;
        this.index = index;
        this.context = context;
    }

    @Override
    public Mono<Void> next(ServerWebExchange exchange) {
        if(index>filters.size()) return Mono.empty();
        GatewayFilter f = filters.get(index);
       return f.filter(exchange,context,new DefaultFilterChain(filters,index+1,context));

    }
}
