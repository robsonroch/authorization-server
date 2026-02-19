package br.com.robson.authorization_server.domain.port;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.domain.model.PreSignupRequest;

/**
 * Porta de repositório de pré-cadastro.
 */
public interface PreSignupRepositoryPort {

	PreSignupRequest save(PreSignupRequest request);

	Optional<PreSignupRequest> findByRequestId(UUID requestId);

	Optional<PreSignupRequest> findByTokenHash(String tokenHash);
}
