package com.yugo.common.config;

import com.yugo.common.exception.YugoErrorDecoder;
import feign.RequestInterceptor;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class FeignConfig {

    @Bean
    public RequestInterceptor jwtAuthInterceptor() {
        return template -> {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getCredentials() instanceof String token) {
                template.header("Authorization", "Bearer " + token);
            }
        };
    }

    @Bean
    public ErrorDecoder feignErrorDecoder() {
        return new YugoErrorDecoder();
    }
}