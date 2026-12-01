package com.udith_nayak.apigateway.filter;

import com.udith_nayak.apigateway.constants.FilterOrder;
import com.udith_nayak.apigateway.core.FilterChain;
import com.udith_nayak.apigateway.core.GatewayContext;
import com.udith_nayak.apigateway.core.GatewayFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.concurrent.TimeUnit;

@Component
public class AccessLogFilter implements GatewayFilter {
    @Override
    public int order() {
        return FilterOrder.ACCESS_LOG;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayContext gatewayContext, FilterChain chain) {
        long startTime = System.nanoTime();

        String method = exchange.getRequest()
                .getMethod()
                .name();

        String path = exchange.getRequest()
                .getURI()
                .getRawPath();

        return chain.next(exchange);
//                .doFinally(signal -> {
//
//                    long duration = TimeUnit.NANOSECONDS
//                            .toMillis(System.nanoTime() - startTime);
//
//                    System.out.println(
//                            "Method: " + method
//                                    + " | Path: " + path
//                                    + " | Status: " + exchange.getResponse().getStatusCode()
//                                    + " | Duration: " + duration + " ms"
//                    );
//                });
    }
}
