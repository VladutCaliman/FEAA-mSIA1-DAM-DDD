package com.adam.gatewayserver.controller;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration public class PostRerouteController {
    @Bean
    public RouteLocator reroutePosts(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(p -> p
                        .path("/api/v1/posts", "/api/v1/posts/**")
                        .filters(f -> f
                                .rewritePath(
                                        "/api/v1/posts/?(?<segment>.*)",
                                        "/posts/${segment}"
                                )
                        )
                        .uri("lb://post")
                )
                .build();
    }
}
