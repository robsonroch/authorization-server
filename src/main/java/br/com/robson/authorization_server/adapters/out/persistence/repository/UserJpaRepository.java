package br.com.robson.authorization_server.adapters.out.persistence.repository;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Repositório JPA de usuário (fase 3).
 */
public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {

	@EntityGraph(attributePaths = {"roles", "permissions", "roles.permissions"})
	Optional<UserEntity> findByUsername(String username);

	@EntityGraph(attributePaths = {"roles", "permissions", "roles.permissions"})
	Optional<UserEntity> findByEmail(String email);

	@EntityGraph(attributePaths = {"roles", "permissions", "roles.permissions"})
	Optional<UserEntity> findById(UUID id);

	@EntityGraph(attributePaths = {"roles", "permissions", "roles.permissions"})
	Page<UserEntity> findAll(Pageable pageable);

	long countByEnabledTrueAndRoles_Name(String name);

	long countByEnabledTrueAndRoles_Id(UUID roleId);
}
