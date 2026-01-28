package PACKAGE_PLACEHOLDER.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.HandlerInterceptor;
import lombok.extern.slf4j.Slf4j;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.UUID;

/**
 * Logging configuration and request interceptor
 * Provides request/response logging and correlation ID management
 */
@Configuration
@Slf4j
public class LoggingConfig implements WebMvcConfigurer {
    
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new RequestLoggingInterceptor());
    }
    
    /**
     * Request logging interceptor for tracking requests
     */
    public static class RequestLoggingInterceptor implements HandlerInterceptor {
        
        private static final String CORRELATION_ID = "X-Correlation-ID";
        private static final String START_TIME = "startTime";
        
        @Override
        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
            // Generate or extract correlation ID
            String correlationId = request.getHeader(CORRELATION_ID);
            if (correlationId == null || correlationId.isEmpty()) {
                correlationId = UUID.randomUUID().toString();
            }
            
            // Add correlation ID to response header
            response.setHeader(CORRELATION_ID, correlationId);
            
            // Store start time for duration calculation
            request.setAttribute(START_TIME, System.currentTimeMillis());
            
            // Log incoming request
            log.info("Incoming request: {} {} - Correlation ID: {}", 
                    request.getMethod(), 
                    request.getRequestURI(), 
                    correlationId);
            
            return true;
        }
        
        @Override
        public void afterCompletion(HttpServletRequest request, HttpServletResponse response, 
                                   Object handler, Exception ex) {
            
            long startTime = (Long) request.getAttribute(START_TIME);
            long duration = System.currentTimeMillis() - startTime;
            String correlationId = response.getHeader(CORRELATION_ID);
            
            // Log response
            log.info("Request completed: {} {} - Status: {} - Duration: {}ms - Correlation ID: {}", 
                    request.getMethod(), 
                    request.getRequestURI(), 
                    response.getStatus(), 
                    duration, 
                    correlationId);
            
            // Log exception if present
            if (ex != null) {
                log.error("Request failed with exception - Correlation ID: {}", correlationId, ex);
            }
        }
    }
}