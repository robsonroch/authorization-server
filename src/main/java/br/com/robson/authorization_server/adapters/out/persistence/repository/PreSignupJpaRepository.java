package br.com.robson.authorization_server.adapters.out.persistence.repository;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PreSignupRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositório JPA de pré-cadastro (fase 3).
 */
public interface PreSignupJpaRepository extends JpaRepository<PreSignupRequestEntity, UUID> {

	Optional<PreSignupRequestEntity> findByTokenHash(String tokenHash);
}
