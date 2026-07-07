package com.freightflow.apigateway.security;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class JwtFilter
        extends AbstractGatewayFilterFactory<JwtFilter.Config> {

    private final JwtService jwtService;

    public JwtFilter(JwtService jwtService) {
        super(Config.class);
        this.jwtService = jwtService;
    }

    public static class Config {

    }

    @Override
    public GatewayFilter apply(Config config) {

        return (exchange, chain) -> {

            if (!exchange.getRequest()
                    .getHeaders()
                    .containsKey("Authorization")) {

                exchange.getResponse()
                        .setStatusCode(HttpStatus.UNAUTHORIZED);

                return exchange.getResponse()
                        .setComplete();
            }

            String token =
                    exchange.getRequest()
                            .getHeaders()
                            .getFirst("Authorization");

            if (token == null ||
                    !token.startsWith("Bearer ")) {

                exchange.getResponse()
                        .setStatusCode(HttpStatus.UNAUTHORIZED);

                return exchange.getResponse()
                        .setComplete();
            }

            token = token.substring(7);

            if (!jwtService.isValid(token)) {

                exchange.getResponse()
                        .setStatusCode(HttpStatus.UNAUTHORIZED);

                return exchange.getResponse()
                        .setComplete();
            }

            return chain.filter(exchange);
        };
    }

}