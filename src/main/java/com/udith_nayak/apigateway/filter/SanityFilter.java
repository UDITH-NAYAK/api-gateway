package com.udith_nayak.apigateway.filter;

import com.udith_nayak.apigateway.constants.FilterOrder;
import com.udith_nayak.apigateway.core.FilterChain;
import com.udith_nayak.apigateway.core.GatewayContext;
import com.udith_nayak.apigateway.core.GatewayFilter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class SanityFilter implements GatewayFilter {
    private static final int  MAX_PATH_LENGTH = 2048;
    @Override
    public int order() {
        return FilterOrder.SANITY;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayContext gatewayContext, FilterChain chain) {
        var request = exchange.getRequest();
        if (request.getMethod() == null) {
            return reject(exchange,HttpStatus.BAD_REQUEST);
        }
        String path=request.getURI().getRawPath();
        if(path==null||path.isBlank()){
            return reject(exchange,HttpStatus.BAD_REQUEST);
        }

        if (path.length() > MAX_PATH_LENGTH) {
            return reject(exchange, HttpStatus.URI_TOO_LONG);
        }

        return chain.next(exchange);
    }

    private Mono<Void>reject(ServerWebExchange exchange, HttpStatus status){
        exchange.getResponse().setStatusCode(status);
        return exchange.getResponse().setComplete();
    }
}
