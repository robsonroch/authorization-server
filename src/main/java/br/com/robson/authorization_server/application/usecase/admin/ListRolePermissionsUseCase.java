package br.com.robson.authorization_server.application.usecase.admin;

import java.util.Set;
import java.util.UUID;

import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ListRolePermissionsUseCase {

    private final RoleAdminPort roleAdminPort;

    public Set<Permission> execute(UUID roleId) {
        return roleAdminPort.listPermissions(roleId);
    }
}
