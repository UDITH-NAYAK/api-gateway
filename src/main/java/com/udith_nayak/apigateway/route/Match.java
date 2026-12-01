package com.udith_nayak.apigateway.route;

import java.net.URI;
import java.util.List;
import java.util.Set;

public record Match(
        String pathPrefix,
        Set<String>methods
) {
    public Match {
        methods = (methods == null) ? Set.of() : Set.copyOf(methods);   // empty = all methods
    }
}
