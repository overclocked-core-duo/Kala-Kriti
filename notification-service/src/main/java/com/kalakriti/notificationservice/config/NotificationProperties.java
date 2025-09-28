package com.kalakriti.notificationservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "kalakriti.notification")
public class NotificationProperties {

    private String defaultFrom = "no-reply@kalakriti.com";

    public String getDefaultFrom() {
        return defaultFrom;
    }

    public void setDefaultFrom(String defaultFrom) {
        this.defaultFrom = defaultFrom;
    }
}
