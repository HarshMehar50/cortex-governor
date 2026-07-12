package com.cortex.governor.ingest.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Configuration
public class SecurityConfig {

    @Bean
    OncePerRequestFilter agentApiKeyFilter(@Value("${governor.ingest.api-key}") String expectedApiKey) {
        return new OncePerRequestFilter() {
            @Override
            protected void doFilterInternal(
                    HttpServletRequest request,
                    HttpServletResponse response,
                    FilterChain filterChain) throws ServletException, IOException {

                if (!request.getRequestURI().startsWith("/ingest/")) {
                    filterChain.doFilter(request, response);
                    return;
                }

                String auth = request.getHeader("Authorization");
                if (auth == null || !auth.equals("Bearer " + expectedApiKey)) {
                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                    return;
                }

                filterChain.doFilter(request, response);
            }
        };
    }
}
