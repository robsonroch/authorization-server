package br.com.robson.authorization_server.application.usecase.admin;

import java.util.UUID;

import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.port.PermissionAdminPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetPermissionUseCase {

    private final PermissionAdminPort permissionAdminPort;

    public Permission execute(UUID id) {
        return permissionAdminPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("permission_nao_encontrada"));
    }
}
