package br.com.robson.authorization_server.application.usecase.admin;

import java.util.Set;
import java.util.UUID;

import br.com.robson.authorization_server.config.AdminProperties;
import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.port.PermissionAdminPort;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RemovePermissionFromRoleUseCase {

    private final RoleAdminPort roleAdminPort;
    private final PermissionAdminPort permissionAdminPort;
    private final AdminProperties adminProperties;

    public Role execute(UUID roleId, Set<UUID> permissionIds, String actor) {
        var critical = adminProperties.getCriticalPermissions();
        if (critical != null && !critical.isEmpty()) {
            permissionIds.forEach(permissionId -> {
                permissionAdminPort.findById(permissionId).ifPresent(permission -> {
                    if (critical.contains(permission.getName())) {
                        throw new IllegalArgumentException("nao_permitido_remover_permissao_critica");
                    }
                });
            });
        }
        Role role = roleAdminPort.removePermissions(roleId, permissionIds);
        log.info("[ADMIN] permissions removed from role. actor={}, roleId={}, permissions={}", actor, roleId, permissionIds);
        return role;
    }
}
