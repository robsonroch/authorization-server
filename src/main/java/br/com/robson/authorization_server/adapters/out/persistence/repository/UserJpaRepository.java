package br.com.robson.authorization_server.adapters.out.persistence.repository;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositório JPA de usuário (fase 3).
 */
public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {

	Optional<UserEntity> findByUsername(String username);

	Optional<UserEntity> findByEmail(String email);
}
