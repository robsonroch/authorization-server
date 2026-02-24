package br.com.robson.authorization_server.application.usecase.admin;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import br.com.robson.authorization_server.domain.model.User;
import br.com.robson.authorization_server.domain.port.UserAdminPort;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ListUsersUseCase {

    private final UserAdminPort userAdminPort;

    public Page<User> execute(int page, int size) {
        return userAdminPort.listUsers(page, size);
    }
}
