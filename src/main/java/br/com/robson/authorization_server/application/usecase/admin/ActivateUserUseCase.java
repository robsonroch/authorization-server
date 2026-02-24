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
public class ActivateUserUseCase {

    private final UserAdminPort userAdminPort;

    public User execute(UUID id, String actor) {
        User user = userAdminPort.activate(id);
        log.info("[ADMIN] user activated. actor={}, userId={}", actor, id);
        return user;
    }
}
