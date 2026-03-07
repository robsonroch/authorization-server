package br.com.robson.authorization_server.application.usecase.admin;

import java.util.Set;
import java.util.UUID;

import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.port.PermissionAdminPort;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import br.com.robson.authorization_server.domain.service.RolePermissionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AssignPermissionToRoleUseCase {

    private final RoleAdminPort roleAdminPort;
    private final PermissionAdminPort permissionAdminPort;
    private final RolePermissionService rolePermissionService;

    public Role execute(UUID roleId, Set<UUID> permissionIds, String actor) {
        Role role = roleAdminPort.findById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("role_nao_encontrada"));
        for (UUID permissionId : permissionIds) {
            Permission permission = permissionAdminPort.findById(permissionId)
                    .orElseThrow(() -> new IllegalArgumentException("permission_nao_encontrada"));
            rolePermissionService.validateAssociation(role, permission);
        }
        role = roleAdminPort.assignPermissions(roleId, permissionIds);
        log.info("[ADMIN] permissions assigned to role. actor={}, roleId={}, permissions={}", actor, roleId, permissionIds);
        return role;
    }
}
