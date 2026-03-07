package br.com.robson.authorization_server.adapters.out.persistence.repository;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

/**
 * Repositório JPA de role (fase 3).
 */
public interface RoleJpaRepository extends JpaRepository<RoleEntity, UUID> {

	Optional<RoleEntity> findByName(String name);

	@EntityGraph(attributePaths = {"permissions"})
	Optional<RoleEntity> findWithPermissionsById(UUID id);

	@EntityGraph(attributePaths = {"permissions"})
	@org.springframework.lang.NonNull
	org.springframework.data.domain.Page<RoleEntity> findAll(@org.springframework.lang.NonNull org.springframework.data.domain.Pageable pageable);

	@EntityGraph(attributePaths = {"permissions"})
	@org.springframework.lang.NonNull
	org.springframework.data.domain.Page<RoleEntity> findAllByType(@org.springframework.lang.NonNull String type,
			@org.springframework.lang.NonNull org.springframework.data.domain.Pageable pageable);

	long countByPermissions_Id(UUID permissionId);
}
