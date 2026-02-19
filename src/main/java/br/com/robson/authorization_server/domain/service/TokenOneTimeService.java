package br.com.robson.authorization_server.domain.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.UUID;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Serviço para geração e validação de tokens de uso único.
 */
@Slf4j
@Service
public class TokenOneTimeService {

    private static final Duration DEFAULT_EXPIRATION = Duration.ofMinutes(15);
    private static final SecureRandom RANDOM = new SecureRandom();

    public String generateToken() {
        byte[] randomBytes = new byte[32];
        RANDOM.nextBytes(randomBytes);
        String randomPart = Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
        return UUID.randomUUID() + "." + randomPart;
    }

    public String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashed = digest.digest(token.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hashed);
        } catch (Exception ex) {
            throw new IllegalStateException("Falha ao gerar hash do token", ex);
        }
    }

    public Instant defaultExpiresAt() {
        return Instant.now().plus(DEFAULT_EXPIRATION);
    }

    public boolean isExpired(Instant expiresAt) {
        return expiresAt == null || Instant.now().isAfter(expiresAt);
    }
}
