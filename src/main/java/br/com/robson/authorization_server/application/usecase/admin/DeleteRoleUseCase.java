package br.com.robson.authorization_server.application.usecase.admin;

import java.util.UUID;

import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import br.com.robson.authorization_server.domain.port.UserAdminPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeleteRoleUseCase {

    private final RoleAdminPort roleAdminPort;
    private final UserAdminPort userAdminPort;

    public void execute(UUID id, String actor) {
        var role = roleAdminPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("role_nao_encontrada"));

        if ("ADMIN".equalsIgnoreCase(role.getName())) {
            throw new IllegalArgumentException("nao_permitido_excluir_role_admin");
        }
        if (userAdminPort.countEnabledUsersWithRoleId(id) > 0) {
            throw new IllegalArgumentException("role_vinculada_a_usuarios_ativos");
        }

        roleAdminPort.delete(id);
        log.info("[ADMIN] role excluida. actor={}, roleId={}", actor, id);
    }
}
