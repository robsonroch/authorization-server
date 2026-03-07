package br.com.robson.authorization_server.application.usecase.admin;

import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.model.RoleType;
import br.com.robson.authorization_server.domain.port.PermissionAdminPort;
import br.com.robson.authorization_server.domain.service.RolePermissionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreatePermissionUseCase {

    private final PermissionAdminPort permissionAdminPort;
    private final RolePermissionService rolePermissionService;

    public Permission execute(String name, String roleType, String description, String actor) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("nome_permission_obrigatorio");
        }
        RoleType parsedRoleType = roleType != null ? RoleType.valueOf(roleType) : null;
        rolePermissionService.validatePermission(parsedRoleType, description);
        permissionAdminPort.findByName(name).ifPresent(permission -> {
            throw new IllegalArgumentException("permission_duplicada");
        });
        Permission permission = permissionAdminPort.create(name.trim(), parsedRoleType.name(), description.trim());
        log.info("[ADMIN] permission criada. actor={}, permissionId={}, name={}, roleType={}", actor, permission.getId(), permission.getName(), permission.getRoleType());
        return permission;
    }
}
