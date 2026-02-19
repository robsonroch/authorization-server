package br.com.robson.authorization_server.domain.model;

import java.time.Instant;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

/**
 * Modelo de domínio para pré-cadastro.
 */
@Data
@Builder
public class PreSignupRequest {

    private UUID requestId;
    private String username;
    private String email;
    private String tokenHash;
    private Instant expiresAt;
    private Instant usedAt;
}
