package br.com.robson.authorization_server.application.usecase.admin;

import java.util.UUID;

import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.port.PermissionAdminPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UpdatePermissionUseCase {

    private final PermissionAdminPort permissionAdminPort;

    public Permission execute(UUID id, String name, String actor) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("nome_permission_obrigatorio");
        }
        permissionAdminPort.findByName(name).ifPresent(existing -> {
            if (!existing.getId().equals(id)) {
                throw new IllegalArgumentException("permission_duplicada");
            }
        });
        Permission permission = permissionAdminPort.update(id, name.trim());
        log.info("[ADMIN] permission atualizada. actor={}, permissionId={}, name={}", actor, permission.getId(), permission.getName());
        return permission;
    }
}
