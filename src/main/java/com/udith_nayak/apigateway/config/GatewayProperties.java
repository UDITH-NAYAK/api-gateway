package com.udith_nayak.apigateway.config;

import com.udith_nayak.apigateway.route.Route;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "gateway")
public record GatewayProperties(List<Route> routes) {
}
