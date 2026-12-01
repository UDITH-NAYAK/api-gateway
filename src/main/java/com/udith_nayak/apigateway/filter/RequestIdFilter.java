package com.udith_nayak.apigateway.filter;

import com.udith_nayak.apigateway.constants.FilterOrder;
import com.udith_nayak.apigateway.core.FilterChain;
import com.udith_nayak.apigateway.core.GatewayContext;
import com.udith_nayak.apigateway.core.GatewayFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class RequestIdFilter implements GatewayFilter {
    private static final String HEADER_NAME = "X-Request-Id";

    @Override
    public int order() {
        return FilterOrder.REQUEST_ID;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayContext ctx, FilterChain chain) {
    String requestId = exchange.getRequest().getHeaders().getFirst(HEADER_NAME);
    if(requestId == null || requestId.isBlank()){
        requestId= UUID.randomUUID().toString();
    }

        System.out.println("REQUEST ID:"+ requestId);
    exchange.getResponse().getHeaders().set(HEADER_NAME,requestId);
    ctx.setRequestId(requestId);
        return chain.next(exchange);
    }
}
