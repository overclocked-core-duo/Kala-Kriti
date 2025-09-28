package com.kalakriti.sharedlibrary.config;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcAutoConfiguration;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

class CorsAutoConfigurationTests {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(WebMvcAutoConfiguration.class, CorsAutoConfiguration.class));

    @Test
    void registersGlobalCorsConfigurerByDefault() {
        contextRunner.run(context -> {
            assertThat(context).hasBean(CorsAutoConfiguration.GLOBAL_CORS_CONFIGURER_BEAN_NAME);
            assertThat(context.getBean(CorsAutoConfiguration.GLOBAL_CORS_CONFIGURER_BEAN_NAME))
                    .isInstanceOf(WebMvcConfigurer.class);
        });
    }

    @Test
    void backsOffWhenDisabled() {
        contextRunner.withPropertyValues("kalakriti.cors.enabled=false").run(context ->
                assertThat(context).doesNotHaveBean(CorsAutoConfiguration.GLOBAL_CORS_CONFIGURER_BEAN_NAME));
    }
}
