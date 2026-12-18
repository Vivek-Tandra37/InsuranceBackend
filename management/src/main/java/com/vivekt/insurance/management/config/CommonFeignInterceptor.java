package com.vivekt.insurance.management.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.UUID;

@Component
public class CommonFeignInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {

        // Content Type
        template.header("Content-Type", "application/json");

        // Accept Header
        template.header("Accept", "application/json");

        // Application Name
        template.header("X-App-Name", "MANAGEMENT-SERVICE");

        // Correlation Id (for tracing)
        template.header("X-Correlation-Id",
                UUID.randomUUID().toString());

        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attributes) {
            String authorization = attributes.getRequest().getHeader(HttpHeaders.AUTHORIZATION);
            if (authorization != null && !authorization.isBlank()) {
                template.header(HttpHeaders.AUTHORIZATION, authorization);
            }
        }
    }
}

