
package com.uteq.sgcf.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class TiempoInterceptor implements HandlerInterceptor {

    // Record request start time
    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) {

        long inicio = System.currentTimeMillis();

        request.setAttribute("tiempoInicio", inicio);

        return true;
    }

    // Calculate request processing time
    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex) {

        long inicio = (long) request.getAttribute("tiempoInicio");
        long fin = System.currentTimeMillis();

        long duracion = fin - inicio;

        System.out.println("========== TIEMPO INTERCEPTOR ==========");
        System.out.println("Request URL: " + request.getRequestURI());
        System.out.println("Processing Time: " + duracion + " ms");
        System.out.println("========================================");
    }
}
