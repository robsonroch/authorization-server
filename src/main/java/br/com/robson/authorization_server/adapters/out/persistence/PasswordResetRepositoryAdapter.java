package br.com.robson.authorization_server.adapters.out.persistence;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.mapper.PasswordResetMapper;
import br.com.robson.authorization_server.adapters.out.persistence.repository.PasswordResetJpaRepository;
import br.com.robson.authorization_server.domain.model.PasswordResetRequest;
import br.com.robson.authorization_server.domain.port.PasswordResetRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Adapter de persistência para reset de senha (fase 3).
 */
@Repository
@RequiredArgsConstructor
public class PasswordResetRepositoryAdapter implements PasswordResetRepositoryPort {

    private final PasswordResetJpaRepository passwordResetJpaRepository;
    private final PasswordResetMapper passwordResetMapper;

    @Override
    public PasswordResetRequest save(PasswordResetRequest request) {
        if (request.getRequestId() != null) {
            return passwordResetJpaRepository.findById(request.getRequestId())
                    .map(existing -> {
                        existing.setEmail(request.getEmail());
                        existing.setTokenHash(request.getTokenHash());
                        existing.setExpiresAt(request.getExpiresAt());
                        existing.setUsedAt(request.getUsedAt());
                        return passwordResetMapper.toDomain(passwordResetJpaRepository.save(existing));
                    })
                    .orElseGet(() -> passwordResetMapper.toDomain(passwordResetJpaRepository.save(passwordResetMapper.toEntity(request))));
        }

        return passwordResetMapper.toDomain(passwordResetJpaRepository.save(passwordResetMapper.toEntity(request)));
    }

    @Override
    public Optional<PasswordResetRequest> findByRequestId(UUID requestId) {
        return passwordResetJpaRepository.findById(requestId).map(passwordResetMapper::toDomain);
    }

    @Override
    public Optional<PasswordResetRequest> findByTokenHash(String tokenHash) {
        return passwordResetJpaRepository.findByTokenHash(tokenHash).map(passwordResetMapper::toDomain);
    }
}
