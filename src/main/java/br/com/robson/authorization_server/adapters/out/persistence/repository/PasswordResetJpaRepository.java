package br.com.robson.authorization_server.adapters.out.persistence.repository;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PasswordResetRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositório JPA de reset de senha (fase 3).
 */
public interface PasswordResetJpaRepository extends JpaRepository<PasswordResetRequestEntity, UUID> {

	Optional<PasswordResetRequestEntity> findByTokenHash(String tokenHash);
}
