package br.com.robson.authorization_server.application.usecase.admin;

import java.util.UUID;

import br.com.robson.authorization_server.domain.port.PermissionAdminPort;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeletePermissionUseCase {

    private final PermissionAdminPort permissionAdminPort;
    private final RoleAdminPort roleAdminPort;

    public void execute(UUID id, String actor) {
        permissionAdminPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("permission_nao_encontrada"));

        if (roleAdminPort.countRolesWithPermission(id) > 0) {
            throw new IllegalArgumentException("permission_vinculada_a_role");
        }

        permissionAdminPort.delete(id);
        log.info("[ADMIN] permission excluida. actor={}, permissionId={}", actor, id);
    }
}
