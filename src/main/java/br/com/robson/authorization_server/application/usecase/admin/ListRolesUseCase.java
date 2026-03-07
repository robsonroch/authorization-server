package br.com.robson.authorization_server.application.usecase.admin;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.model.RoleType;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ListRolesUseCase {

    private final RoleAdminPort roleAdminPort;

    public Page<Role> execute(int page, int size) {
        return roleAdminPort.listRoles(page, size);
    }

    public java.util.List<Role> executeByRoleType(RoleType roleType) {
        return roleAdminPort.listRolesByType(roleType);
    }
}
