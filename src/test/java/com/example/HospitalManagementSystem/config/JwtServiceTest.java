/*
 * Checks that generated tokens can be read and expired tokens are rejected.
 */
package com.example.HospitalManagementSystem.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.JwtException;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {
    private static final String SECRET = "a-test-secret-that-is-at-least-32-bytes-long";

    @Test
    void tokenContainsTheUsername() {
        JwtService service = new JwtService(SECRET, 60000);
        String token = service.generateToken("alice");
        assertEquals("alice", service.extractUsername(token));
    }

    @Test
    void expiredTokenIsRejected() throws InterruptedException {
        JwtService service = new JwtService(SECRET, 1);
        String token = service.generateToken("alice");
        Thread.sleep(20);
        assertThrows(JwtException.class, () -> service.extractUsername(token));
    }

    @Test
    void changedTokenIsRejected() {
        JwtService service = new JwtService(SECRET, 60000);
        String token = service.generateToken("alice");
        String changed = "x" + token.substring(1);
        assertThrows(JwtException.class, () -> service.extractUsername(changed));
    }
}
