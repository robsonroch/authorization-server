package br.com.robson.authorization_server.application.usecase.admin;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.robson.authorization_server.domain.model.User;
import br.com.robson.authorization_server.domain.port.UserAdminPort;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetUserUseCase {

    private final UserAdminPort userAdminPort;

    public User execute(UUID id) {
        return userAdminPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("usuario_nao_encontrado"));
    }
}
