package com.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot entry point. Component scanning covers {@code com.controller} and {@code com.model}
 * in addition to this package.
 * <p>
 * JSON null-exclusion is configured through {@code spring.jackson.default-property-inclusion}
 * in application.properties, so Boot's auto-configured JsonMapper is kept intact.
 */
@SpringBootApplication(scanBasePackages = {"com.boot", "com.controller", "com.model"})
public class SpringbootApp {
    public static void main(String[] args) {
        SpringApplication.run(SpringbootApp.class, args);
    }
}
