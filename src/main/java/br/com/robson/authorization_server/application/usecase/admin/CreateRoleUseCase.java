package br.com.robson.authorization_server.application.usecase.admin;

import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.model.RoleType;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import br.com.robson.authorization_server.domain.service.RolePermissionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateRoleUseCase {

    private final RoleAdminPort roleAdminPort;
    private final RolePermissionService rolePermissionService;

    public Role execute(String name, RoleType type, String description, String actor) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("nome_role_obrigatorio");
        }
        rolePermissionService.validateRole(type, description);
        roleAdminPort.findByName(name).ifPresent(role -> {
            throw new IllegalArgumentException("role_duplicada");
        });
        Role role = roleAdminPort.create(name.trim(), type, description.trim());
        log.info("[ADMIN] role criada. actor={}, roleId={}, name={}, type={}", actor, role.getId(), role.getName(), role.getType());
        return role;
    }
}
