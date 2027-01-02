package com.project.back_end.services;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class TokenService {

    private static final long TOKEN_TTL_HOURS = 24;
    private final Map<String, TokenSession> activeTokens = new ConcurrentHashMap<>();

    public String generateToken(String subject, String role) {
        String raw = subject + ":" + role + ":" + UUID.randomUUID() + ":" + Instant.now().toEpochMilli();
        String token = Base64.getUrlEncoder().withoutPadding()
                .encodeToString(sha256(raw));
        Instant expiresAt = Instant.now().plus(TOKEN_TTL_HOURS, ChronoUnit.HOURS);
        activeTokens.put(token, new TokenSession(subject, role, expiresAt));
        return token;
    }

    public boolean validateToken(String token) {
        if (token == null || token.isBlank()) {
            return false;
        }
        TokenSession session = activeTokens.get(token);
        if (session == null) {
            return false;
        }
        if (Instant.now().isAfter(session.expiresAt())) {
            activeTokens.remove(token);
            return false;
        }
        return true;
    }

    public String extractSubject(String token) {
        TokenSession session = activeTokens.get(token);
        return session != null ? session.subject() : null;
    }

    public String extractRole(String token) {
        TokenSession session = activeTokens.get(token);
        return session != null ? session.role() : null;
    }

    public void revokeToken(String token) {
        activeTokens.remove(token);
    }

    private byte[] sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return digest.digest(value.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 not available", ex);
        }
    }

    private record TokenSession(String subject, String role, Instant expiresAt) {}
}
