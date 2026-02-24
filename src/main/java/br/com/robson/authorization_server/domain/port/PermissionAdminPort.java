package br.com.robson.authorization_server.domain.port;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;

import br.com.robson.authorization_server.domain.model.Permission;

public interface PermissionAdminPort {

    Page<Permission> listPermissions(int page, int size);

    Optional<Permission> findById(UUID id);

    Optional<Permission> findByName(String name);

    Permission create(String name);

    Permission update(UUID id, String name);

    void delete(UUID id);
}
