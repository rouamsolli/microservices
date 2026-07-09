package com.example.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("product_service", r -> r
                        .path("/api/products/**")
                        .filters(f -> f
                                .circuitBreaker(config -> config
                                        .setName("productServiceCB")
                                        .setFallbackUri("forward:/fallback/products"))
                                .retry(config -> config
                                        .setRetries(3)
                                        .setStatuses(java.util.List.of(
                                                org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR))
                                        .setMethods(java.util.Set.of(
                                                org.springframework.http.HttpMethod.GET))
                                        .setBackoff(java.time.Duration.ofMillis(100),
                                                java.time.Duration.ofMillis(1000), 2, true)))
                        .uri("lb://product-service"))
                
                .route("order_service", r -> r
                        .path("/api/orders/**")
                        .filters(f -> f
                                .circuitBreaker(config -> config
                                        .setName("orderServiceCB")
                                        .setFallbackUri("forward:/fallback/orders"))
                                .retry(config -> config
                                        .setRetries(3)
                                        .setStatuses(java.util.List.of(
                                                org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR))
                                        .setMethods(java.util.Set.of(
                                                org.springframework.http.HttpMethod.GET))
                                        .setBackoff(java.time.Duration.ofMillis(100),
                                                java.time.Duration.ofMillis(1000), 2, true)))
                        .uri("lb://order-service"))
                
                .route("user_service", r -> r
                        .path("/api/users/**")
                        .filters(f -> f
                                .circuitBreaker(config -> config
                                        .setName("userServiceCB")
                                        .setFallbackUri("forward:/fallback/users"))
                                .retry(config -> config
                                        .setRetries(3)
                                        .setStatuses(java.util.List.of(
                                                org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR))
                                        .setMethods(java.util.Set.of(
                                                org.springframework.http.HttpMethod.GET))
                                        .setBackoff(java.time.Duration.ofMillis(100),
                                                java.time.Duration.ofMillis(1000), 2, true)))
                        .uri("lb://user-service"))
                .build();
    }
}