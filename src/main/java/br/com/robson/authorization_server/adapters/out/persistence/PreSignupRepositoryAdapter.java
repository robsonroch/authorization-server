package br.com.robson.authorization_server.adapters.out.persistence;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.mapper.PreSignupMapper;
import br.com.robson.authorization_server.adapters.out.persistence.repository.PreSignupJpaRepository;
import br.com.robson.authorization_server.domain.model.PreSignupRequest;
import br.com.robson.authorization_server.domain.port.PreSignupRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Adapter de persistência para pré-cadastro (fase 3).
 */
@Repository
@RequiredArgsConstructor
public class PreSignupRepositoryAdapter implements PreSignupRepositoryPort {

    private final PreSignupJpaRepository preSignupJpaRepository;
    private final PreSignupMapper preSignupMapper;

    @Override
    public PreSignupRequest save(PreSignupRequest request) {
        if (request.getRequestId() != null) {
            return preSignupJpaRepository.findById(request.getRequestId())
                    .map(existing -> {
                        existing.setUsername(request.getUsername());
                        existing.setEmail(request.getEmail());
                        existing.setTokenHash(request.getTokenHash());
                        existing.setExpiresAt(request.getExpiresAt());
                        existing.setUsedAt(request.getUsedAt());
                        return preSignupMapper.toDomain(preSignupJpaRepository.save(existing));
                    })
                    .orElseGet(() -> preSignupMapper.toDomain(preSignupJpaRepository.save(preSignupMapper.toEntity(request))));
        }

        return preSignupMapper.toDomain(preSignupJpaRepository.save(preSignupMapper.toEntity(request)));
    }

    @Override
    public Optional<PreSignupRequest> findByRequestId(UUID requestId) {
        return preSignupJpaRepository.findById(requestId).map(preSignupMapper::toDomain);
    }

    @Override
    public Optional<PreSignupRequest> findByTokenHash(String tokenHash) {
        return preSignupJpaRepository.findByTokenHash(tokenHash).map(preSignupMapper::toDomain);
    }
}
