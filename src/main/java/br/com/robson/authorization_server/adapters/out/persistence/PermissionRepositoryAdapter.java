package br.com.robson.authorization_server.adapters.out.persistence;

import br.com.robson.authorization_server.adapters.out.persistence.repository.PermissionJpaRepository;
import br.com.robson.authorization_server.domain.port.PermissionRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Adapter de persistência para permissões (fase 3).
 */
@Repository
@RequiredArgsConstructor
public class PermissionRepositoryAdapter implements PermissionRepositoryPort {

    private final PermissionJpaRepository permissionJpaRepository;
}
