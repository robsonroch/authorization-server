package br.com.robson.authorization_server.application.usecase.admin;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GetRoleUseCase {

    private final RoleAdminPort roleAdminPort;

    public Role execute(UUID id) {
        return roleAdminPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("role_nao_encontrada"));
    }
}
