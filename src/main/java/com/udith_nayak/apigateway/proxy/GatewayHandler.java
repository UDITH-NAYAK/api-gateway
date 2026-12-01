package com.udith_nayak.apigateway.proxy;

import com.udith_nayak.apigateway.core.DefaultFilterChain;
import com.udith_nayak.apigateway.core.GatewayContext;
import com.udith_nayak.apigateway.core.GatewayFilter;
import com.udith_nayak.apigateway.route.RouteMatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebHandler;
import reactor.core.publisher.Mono;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

@Component
public class GatewayHandler implements WebHandler {

    private static final Logger log = LoggerFactory.getLogger(GatewayHandler.class);
    private final List<GatewayFilter> filters;
    // Drop hop-by-hop headers before forwarding requests downstream
    private static final Set<String> HOP_BY_HOP_HEADERS = Set.of(
            "connection",
            "keep-alive",
            "proxy-authentication",
            "proxy-authorization",
            "te",
            "trailer",
            "transfer-encoding",
            "upgrade",
            "host"
    );


    public GatewayHandler(List<GatewayFilter>filters) {
        if (filters.isEmpty()) System.out.println("filters are empty");
        filters=filters.stream().sorted(Comparator.comparingInt(GatewayFilter::order)).toList();
        this.filters=filters;filters.forEach(filter ->
                System.out.println(filter.getClass().getSimpleName())
        );
    }

    @Override
    public Mono<Void> handle(ServerWebExchange exchange) {
        GatewayContext ctx=new GatewayContext();
        exchange.getAttributes().put(GatewayContext.KEY,ctx);
        return new DefaultFilterChain(filters,0,ctx).next(exchange);





//        ServerHttpRequest request = exchange.getRequest();
//        String method = request.getMethod() != null ? request.getMethod().name() : HttpMethod.GET.name();
//        String path = request.getURI().getRawPath();
//        String requestId = request.getId();
//
//        var routeOut = routeMatcher.match(path);
//        if (routeOut.isEmpty()) {
//            log.debug("No matching route found [requestId={}, method={}, path={}]", requestId, method, path);
//            exchange.getResponse().setStatusCode(HttpStatus.NOT_FOUND);
//            return exchange.getResponse().setComplete();
//        }
//
//        var matchedRoute = routeOut.get();
//        log.info("Matched route [requestId={}, method={}, path={}, route={}]",
//                requestId, method, path, matchedRoute);
//
//        exchange.getResponse().setStatusCode(HttpStatus.NOT_IMPLEMENTED);
//        return new DefaultWe
    }
}