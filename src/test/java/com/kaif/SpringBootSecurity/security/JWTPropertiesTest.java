package com.kaif.SpringBootSecurity.security;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JWTPropertiesTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = "too-short")
    void rejectsMissingOrShortKey(String key) {
        JWTProperties properties = new JWTProperties();
        properties.setSecretKey(key);

        assertThrows(IllegalStateException.class, properties::validate);
    }

    @Test
    void acceptsLongKey() {
        JWTProperties properties = new JWTProperties();
        properties.setSecretKey("x".repeat(32));

        assertDoesNotThrow(properties::validate);
    }
}
