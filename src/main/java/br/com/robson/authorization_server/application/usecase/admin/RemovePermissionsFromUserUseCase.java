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
public class RemovePermissionsFromUserUseCase {

    private final UserAdminPort userAdminPort;

    public User execute(UUID id, Set<UUID> permissionIds, String actor) {
        User updated = userAdminPort.removePermissions(id, permissionIds);
        log.info("[ADMIN] permissions removed. actor={}, userId={}, permissions={}", actor, id, permissionIds);
        return updated;
    }
}
