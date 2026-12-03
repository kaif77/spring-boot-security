package com.kaif.SpringBootSecurity.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JWTIssuerTest {

    private static final String KEY = "test-only-secret-key-0123456789abcdef";

    private JWTIssuer issuer;

    @BeforeEach
    void setUp() {
        JWTProperties properties = new JWTProperties();
        properties.setSecretKey(KEY);
        issuer = new JWTIssuer(properties);
    }

    @Test
    void tokenCarriesUserDetails() {
        String token = issuer.issue(42L, "user@example.com", List.of("DEV", "ADMIN"));

        DecodedJWT jwt = JWT.require(Algorithm.HMAC256(KEY)).build().verify(token);

        assertEquals("42", jwt.getSubject());
        assertEquals("user@example.com", jwt.getClaim("e").asString());
        assertEquals(List.of("DEV", "ADMIN"), jwt.getClaim("a").asList(String.class));
    }

    @Test
    void tokenExpiresInAboutOneHour() {
        String token = issuer.issue(1L, "user@example.com", List.of());

        Duration remaining = Duration.between(Instant.now(), JWT.decode(token).getExpiresAtAsInstant());

        assertTrue(remaining.compareTo(Duration.ofMinutes(59)) > 0);
        assertTrue(remaining.compareTo(Duration.ofHours(1)) <= 0);
    }

    @Test
    void tokenIsRejectedWithAnotherKey() {
        String token = issuer.issue(1L, "user@example.com", List.of());

        var verifier = JWT.require(Algorithm.HMAC256("another-key-0123456789abcdef012345")).build();

        assertThrows(SignatureVerificationException.class, () -> verifier.verify(token));
    }
}
