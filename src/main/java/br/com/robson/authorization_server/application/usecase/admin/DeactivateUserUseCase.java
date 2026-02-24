package br.com.robson.authorization_server.application.usecase.admin;

import java.util.UUID;

import br.com.robson.authorization_server.domain.model.User;
import br.com.robson.authorization_server.domain.port.UserAdminPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeactivateUserUseCase {

    private final UserAdminPort userAdminPort;

    public User execute(UUID id, String actor) {
        if (actor != null && actor.equals(id.toString())) {
            throw new IllegalArgumentException("nao_permitido_desativar_si_mesmo");
        }

        User user = userAdminPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("usuario_nao_encontrado"));

        boolean isAdmin = user.getRoles().stream().anyMatch(role -> "ADMIN".equalsIgnoreCase(role.getName()));
        if (isAdmin && userAdminPort.countEnabledUsersWithRoleName("ADMIN") <= 1) {
            throw new IllegalArgumentException("nao_permitido_desativar_ultimo_admin");
        }

        User updated = userAdminPort.deactivate(id);
        log.info("[ADMIN] user deactivated. actor={}, userId={}", actor, id);
        return updated;
    }
}
