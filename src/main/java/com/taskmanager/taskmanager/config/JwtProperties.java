package com.taskmanager.taskmanager.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

@Configuration
@ConfigurationProperties(prefix="application.security")
@Data
@Validated
public class JwtProperties {

    private final Jwt jwt = new Jwt();

    @Data
    public static class Jwt{

        @NotBlank(message = "JWT Secret Key cannot be empty")
        private String secretKey;

        @Min(value=1000, message="Expiration must be at least 1 second (1000ms)")
        private long expiration;
    }
}
