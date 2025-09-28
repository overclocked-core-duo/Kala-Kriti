package com.kalakriti.sharedlibrary.config;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.cors.CorsConfiguration;

@Validated
@ConfigurationProperties(prefix = "kalakriti.cors")
public class CorsProperties {

    private boolean enabled = true;

    private boolean allowCredentials = true;

    private Duration maxAge = Duration.ofHours(1);

    private final List<String> allowedOriginPatterns = new ArrayList<>(List.of(CorsConfiguration.ALL));

    private final List<String> allowedOrigins = new ArrayList<>();

    private final List<String> allowedMethods = new ArrayList<>(List.of(CorsConfiguration.ALL));

    private final List<String> allowedHeaders = new ArrayList<>(List.of(CorsConfiguration.ALL));

    private final List<String> exposedHeaders = new ArrayList<>();

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isAllowCredentials() {
        return allowCredentials;
    }

    public void setAllowCredentials(boolean allowCredentials) {
        this.allowCredentials = allowCredentials;
    }

    public Duration getMaxAge() {
        return maxAge;
    }

    public void setMaxAge(Duration maxAge) {
        this.maxAge = maxAge;
    }

    public List<String> getAllowedOriginPatterns() {
        return allowedOriginPatterns;
    }

    public List<String> getAllowedOrigins() {
        return allowedOrigins;
    }

    public List<String> getAllowedMethods() {
        return allowedMethods;
    }

    public List<String> getAllowedHeaders() {
        return allowedHeaders;
    }

    public List<String> getExposedHeaders() {
        return exposedHeaders;
    }
}
