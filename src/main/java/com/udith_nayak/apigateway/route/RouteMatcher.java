package com.udith_nayak.apigateway.route;

import com.udith_nayak.apigateway.config.GatewayProperties;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Component
public class RouteMatcher {

    private final List<Route> routes;
    public RouteMatcher(GatewayProperties props){
        this.routes = props.routes().stream()
                .sorted(Comparator.comparingInt((Route r)->r.match().pathPrefix().length()).reversed()).toList();
    }
    public Optional<Route>match(String path){
        return
        routes.stream()
                .filter(route->route.match().pathPrefix().equals(path)||
                        path.startsWith(route.match().pathPrefix()+"/")).findFirst();
    }
}
