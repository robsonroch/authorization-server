package br.com.robson.authorization_server.adapters.out.persistence.repository;

import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositório JPA de role (fase 3).
 */
public interface RoleJpaRepository extends JpaRepository<RoleEntity, UUID> {
}
