package br.com.robson.authorization_server.domain.port;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.data.domain.Page;

import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.model.Role;

public interface RoleAdminPort {

    Page<Role> listRoles(int page, int size);

    Optional<Role> findById(UUID id);

    Optional<Role> findByName(String name);

    Role create(String name);

    Role update(UUID id, String name);

    void delete(UUID id);

    Set<Permission> listPermissions(UUID roleId);

    Role assignPermissions(UUID roleId, Set<UUID> permissionIds);

    Role removePermissions(UUID roleId, Set<UUID> permissionIds);

    long countRolesWithPermission(UUID permissionId);
}
