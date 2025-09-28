package com.kalakriti.sharedlibrary.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.lang.NonNull;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.CorsRegistration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@AutoConfiguration
@ConditionalOnClass(WebMvcConfigurer.class)
@EnableConfigurationProperties(CorsProperties.class)
public class CorsAutoConfiguration {

    public static final String GLOBAL_CORS_CONFIGURER_BEAN_NAME = "globalCorsConfigurer";

    @Bean(name = GLOBAL_CORS_CONFIGURER_BEAN_NAME)
    @ConditionalOnMissingBean(name = GLOBAL_CORS_CONFIGURER_BEAN_NAME)
    @ConditionalOnProperty(prefix = "kalakriti.cors", name = "enabled", havingValue = "true", matchIfMissing = true)
    public WebMvcConfigurer globalCorsConfigurer(CorsProperties properties) {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(@NonNull CorsRegistry registry) {
                CorsRegistration registration = registry.addMapping("/**");
                applyOrigins(registration, properties);
                if (!properties.getAllowedMethods().isEmpty()) {
                    registration.allowedMethods(properties.getAllowedMethods().toArray(String[]::new));
                }
                if (!properties.getAllowedHeaders().isEmpty()) {
                    registration.allowedHeaders(properties.getAllowedHeaders().toArray(String[]::new));
                }
                if (!properties.getExposedHeaders().isEmpty()) {
                    registration.exposedHeaders(properties.getExposedHeaders().toArray(String[]::new));
                }
                registration.allowCredentials(properties.isAllowCredentials());
                registration.maxAge(properties.getMaxAge().toSeconds());
            }
        };
    }

    private void applyOrigins(CorsRegistration registration, CorsProperties properties) {
        var patterns = properties.getAllowedOriginPatterns();
        if (!patterns.isEmpty()) {
            registration.allowedOriginPatterns(patterns.toArray(String[]::new));
        }
        var origins = properties.getAllowedOrigins();
        if (!origins.isEmpty()) {
            registration.allowedOrigins(origins.toArray(String[]::new));
        }
        if (patterns.isEmpty() && origins.isEmpty()) {
            registration.allowedOriginPatterns(CorsConfiguration.ALL);
        }
    }
}
