package br.com.robson.authorization_server.domain.port;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.data.domain.Page;

import br.com.robson.authorization_server.domain.model.User;

public interface UserAdminPort {

    Page<User> listUsers(int page, int size);

    Optional<User> findById(UUID id);

    User activate(UUID id);

    User deactivate(UUID id);

    User assignRoles(UUID id, Set<UUID> roleIds);

    User removeRoles(UUID id, Set<UUID> roleIds);

    User assignPermissions(UUID id, Set<UUID> permissionIds);

    User removePermissions(UUID id, Set<UUID> permissionIds);

    long countEnabledUsersWithRoleName(String roleName);

    long countEnabledUsersWithRoleId(UUID roleId);
}
