
package com.uteq.sgcf.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class AuditoriaFilter extends OncePerRequestFilter {

    // Register HTTP request information
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String metodo = request.getMethod();
        String url = request.getRequestURI();

        System.out.println("========== AUDITORIA FILTER ==========");
        System.out.println("HTTP Method: " + metodo);
        System.out.println("Request URL: " + url);

        try {
            filterChain.doFilter(request, response);
        } finally {
            System.out.println("HTTP Status: " + response.getStatus());
            System.out.println("======================================");
        }
    }
}
