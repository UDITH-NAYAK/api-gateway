package com.udith_nayak.apigateway.config;

import com.udith_nayak.apigateway.proxy.GatewayHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.server.reactive.HttpHandler;
import org.springframework.web.server.adapter.WebHttpHandlerBuilder;

@Configuration
public class GatewayHttpHandlerConfiguration {
    @Bean
    public HttpHandler httpHandler(GatewayHandler gatewayHandler){
        return WebHttpHandlerBuilder.webHandler(gatewayHandler).build();
    }
}
