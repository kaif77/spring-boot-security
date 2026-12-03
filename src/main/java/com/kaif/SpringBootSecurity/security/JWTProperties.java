package com.kaif.SpringBootSecurity.security;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
@Setter
@ConfigurationProperties("secret.jwt")
public class JWTProperties {
    private String secretKey;

    @PostConstruct
    void validate() {
        if (secretKey == null || secretKey.length() < 32) {
            throw new IllegalStateException(
                    "Set the JWT_SECRET environment variable to a random value of at least 32 characters");
        }
    }
}
