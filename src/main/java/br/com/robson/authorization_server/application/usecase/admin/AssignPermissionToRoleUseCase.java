package br.com.robson.authorization_server.application.usecase.admin;

import java.util.Set;
import java.util.UUID;

import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AssignPermissionToRoleUseCase {

    private final RoleAdminPort roleAdminPort;

    public Role execute(UUID roleId, Set<UUID> permissionIds, String actor) {
        Role role = roleAdminPort.assignPermissions(roleId, permissionIds);
        log.info("[ADMIN] permissions assigned to role. actor={}, roleId={}, permissions={}", actor, roleId, permissionIds);
        return role;
    }
}
