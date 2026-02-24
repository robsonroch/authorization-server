package br.com.robson.authorization_server.application.usecase.admin;

import java.util.UUID;

import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UpdateRoleUseCase {

    private final RoleAdminPort roleAdminPort;

    public Role execute(UUID id, String name, String actor) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("nome_role_obrigatorio");
        }
        roleAdminPort.findByName(name).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new IllegalArgumentException("role_duplicada");
            }
        });
        Role role = roleAdminPort.update(id, name.trim());
        log.info("[ADMIN] role atualizada. actor={}, roleId={}, name={}", actor, role.getId(), role.getName());
        return role;
    }
}
