package br.com.robson.authorization_server.domain.port;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.domain.model.PasswordResetRequest;

/**
 * Porta de repositório de reset de senha.
 */
public interface PasswordResetRepositoryPort {

	PasswordResetRequest save(PasswordResetRequest request);

	Optional<PasswordResetRequest> findByRequestId(UUID requestId);

	Optional<PasswordResetRequest> findByTokenHash(String tokenHash);
}
