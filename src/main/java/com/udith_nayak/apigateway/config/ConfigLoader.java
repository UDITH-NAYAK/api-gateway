//package com.udith_nayak.apigateway.config;
//
//import com.udith_nayak.apigateway.route.Route;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Component
//public class ConfigLoader {
//
//    private final ConfigValidator validator;
//
//    public RouteTable load(RoutesFile file) {
//        List<String> errors = validator.validate(file);
//        if (!errors.isEmpty()) {
//            throw new InvalidConfigException(errors);   // nothing is created or swapped
//        }
//
//        List<Route> routes = file.routes().stream()
//                .map(this::toRoute)                      // Route instances created here
//                .toList();
//
//        return new RouteTable(routes);                   // sorts by prefix length, builds pools
//    }
//
//    private Route toRoute(RouteEntry e) {
//        return new Route(e.id(), e.match(), e.stripPrefix(), e.targets(), e.balancer(),
//                e.auth(), e.rateLimit(), e.timeout(), e.retry(),
//                e.breaker(), e.bulkhead(), e.health());
//    }
//}
