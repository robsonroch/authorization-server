package br.com.robson.authorization_server.application.usecase.admin;

import java.util.Set;
import java.util.UUID;

import br.com.robson.authorization_server.domain.model.User;
import br.com.robson.authorization_server.domain.port.UserAdminPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RemoveRolesFromUserUseCase {

    private final UserAdminPort userAdminPort;

    public User execute(UUID id, Set<UUID> roleIds, String actor) {
        User user = userAdminPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("usuario_nao_encontrado"));

        boolean removingAdmin = user.getRoles().stream()
                .anyMatch(role -> "ADMIN".equalsIgnoreCase(role.getName()) && roleIds.contains(role.getId()));
        if (removingAdmin && userAdminPort.countEnabledUsersWithRoleName("ADMIN") <= 1) {
            throw new IllegalArgumentException("nao_permitido_remover_ultimo_admin");
        }

        User updated = userAdminPort.removeRoles(id, roleIds);
        log.info("[ADMIN] roles removed. actor={}, userId={}, roles={}", actor, id, roleIds);
        return updated;
    }
}
