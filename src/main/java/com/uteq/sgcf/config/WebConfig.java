
package com.uteq.sgcf.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final TiempoInterceptor tiempoInterceptor;

    // Constructor dependency injection
    public WebConfig(TiempoInterceptor tiempoInterceptor) {
        this.tiempoInterceptor = tiempoInterceptor;
    }

    // Register the interceptor
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tiempoInterceptor)
                .addPathPatterns("/api/**");
    }
}
