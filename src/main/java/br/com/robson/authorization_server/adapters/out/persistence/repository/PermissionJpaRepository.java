package br.com.robson.authorization_server.adapters.out.persistence.repository;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositório JPA de permissão (fase 3).
 */
public interface PermissionJpaRepository extends JpaRepository<PermissionEntity, UUID> {

	Optional<PermissionEntity> findByName(String name);

	org.springframework.data.domain.Page<PermissionEntity> findAllByRoleType(String roleType, org.springframework.data.domain.Pageable pageable);
}
