package br.com.robson.authorization_server.adapters.out.persistence;

import br.com.robson.authorization_server.adapters.out.persistence.repository.RoleJpaRepository;
import br.com.robson.authorization_server.domain.port.RoleRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Adapter de persistência para roles (fase 3).
 */
@Repository
@RequiredArgsConstructor
public class RoleRepositoryAdapter implements RoleRepositoryPort {

    private final RoleJpaRepository roleJpaRepository;
}
