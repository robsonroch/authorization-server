package br.com.robson.authorization_server.application.usecase.admin;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.port.PermissionAdminPort;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ListPermissionsUseCase {

    private final PermissionAdminPort permissionAdminPort;

    public Page<Permission> execute(int page, int size) {
        return permissionAdminPort.listPermissions(page, size);
    }
}
