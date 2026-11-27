package com.adam.gatewayserver.controller;


import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration public class UserRerouteController {
    @Bean public RouteLocator festivalRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(p -> p
                        .path("/api/v1/user/**")
                        .filters(f -> f
                                .rewritePath(
                                        "/api/v1/user/(?<segment>.*)",
                                        "/user/${segment}"
                                )
                        )
                        .uri("lb://user")
                )
                .build();
    }
}
