package com.udith_nayak.apigateway.filter;

import com.udith_nayak.apigateway.config.GatewayProperties;
import com.udith_nayak.apigateway.constants.FilterOrder;
import com.udith_nayak.apigateway.core.FilterChain;
import com.udith_nayak.apigateway.core.GatewayContext;
import com.udith_nayak.apigateway.core.GatewayFilter;
import com.udith_nayak.apigateway.route.Route;
import com.udith_nayak.apigateway.route.RouteMatcher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Component
public class RouteFilter implements GatewayFilter {
    private final RouteMatcher matcher;

    public RouteFilter(RouteMatcher matcher){
        this.matcher=matcher;
    }
    @Override
    public int order() {
        return FilterOrder.ROUTE;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayContext ctx, FilterChain chain) {
        String path=exchange.getRequest().getURI().getRawPath();
        Optional<Route> route = matcher.match(path);

        if(route.isEmpty()) {
            exchange.getResponse().setStatusCode(HttpStatus.NOT_FOUND);
            return exchange.getResponse().setComplete();
        }
        ctx.setRoute(route.get());
        return exchange.getResponse().setComplete();
    }
}
