package br.com.robson.authorization_server.adapters.in.rest;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.robson.authorization_server.adapters.in.rest.api.AdminApi;
import br.com.robson.authorization_server.adapters.in.rest.dto.*;
import br.com.robson.authorization_server.application.usecase.admin.ActivateUserUseCase;
import br.com.robson.authorization_server.application.usecase.admin.AdminAuditHelper;
import br.com.robson.authorization_server.application.usecase.admin.AssignPermissionToRoleUseCase;
import br.com.robson.authorization_server.application.usecase.admin.AssignPermissionsToUserUseCase;
import br.com.robson.authorization_server.application.usecase.admin.AssignRolesToUserUseCase;
import br.com.robson.authorization_server.application.usecase.admin.CreatePermissionUseCase;
import br.com.robson.authorization_server.application.usecase.admin.CreateRoleUseCase;
import br.com.robson.authorization_server.application.usecase.admin.DeactivateUserUseCase;
import br.com.robson.authorization_server.application.usecase.admin.DeletePermissionUseCase;
import br.com.robson.authorization_server.application.usecase.admin.DeleteRoleUseCase;
import br.com.robson.authorization_server.application.usecase.admin.GetPermissionUseCase;
import br.com.robson.authorization_server.application.usecase.admin.GetRoleUseCase;
import br.com.robson.authorization_server.application.usecase.admin.GetUserUseCase;
import br.com.robson.authorization_server.application.usecase.admin.ListPermissionsUseCase;
import br.com.robson.authorization_server.application.usecase.admin.ListRolePermissionsUseCase;
import br.com.robson.authorization_server.application.usecase.admin.ListRolesUseCase;
import br.com.robson.authorization_server.application.usecase.admin.ListUsersUseCase;
import br.com.robson.authorization_server.application.usecase.admin.RemovePermissionFromRoleUseCase;
import br.com.robson.authorization_server.application.usecase.admin.RemovePermissionsFromUserUseCase;
import br.com.robson.authorization_server.application.usecase.admin.RemoveRolesFromUserUseCase;
import br.com.robson.authorization_server.application.usecase.admin.UpdatePermissionUseCase;
import br.com.robson.authorization_server.application.usecase.admin.UpdateRoleUseCase;
import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.model.RoleType;
import br.com.robson.authorization_server.domain.model.User;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

/**
 * Adapter REST para endpoints administrativos.
 */
@RestController
@PreAuthorize("hasRole('ADMIN')")
public class AdminApiController implements AdminApi {

    private final ListUsersUseCase listUsersUseCase;
    private final GetUserUseCase getUserUseCase;
    private final ActivateUserUseCase activateUserUseCase;
    private final DeactivateUserUseCase deactivateUserUseCase;
    private final AssignRolesToUserUseCase assignRolesToUserUseCase;
    private final RemoveRolesFromUserUseCase removeRolesFromUserUseCase;
    private final AssignPermissionsToUserUseCase assignPermissionsToUserUseCase;
    private final RemovePermissionsFromUserUseCase removePermissionsFromUserUseCase;
    private final ListRolesUseCase listRolesUseCase;
    private final GetRoleUseCase getRoleUseCase;
    private final CreateRoleUseCase createRoleUseCase;
    private final UpdateRoleUseCase updateRoleUseCase;
    private final DeleteRoleUseCase deleteRoleUseCase;
    private final ListRolePermissionsUseCase listRolePermissionsUseCase;
    private final AssignPermissionToRoleUseCase assignPermissionToRoleUseCase;
    private final RemovePermissionFromRoleUseCase removePermissionFromRoleUseCase;
    private final ListPermissionsUseCase listPermissionsUseCase;
    private final GetPermissionUseCase getPermissionUseCase;
    private final CreatePermissionUseCase createPermissionUseCase;
    private final UpdatePermissionUseCase updatePermissionUseCase;
    private final DeletePermissionUseCase deletePermissionUseCase;

    public AdminApiController(
            ListUsersUseCase listUsersUseCase,
            GetUserUseCase getUserUseCase,
            ActivateUserUseCase activateUserUseCase,
            DeactivateUserUseCase deactivateUserUseCase,
            AssignRolesToUserUseCase assignRolesToUserUseCase,
            RemoveRolesFromUserUseCase removeRolesFromUserUseCase,
            AssignPermissionsToUserUseCase assignPermissionsToUserUseCase,
            RemovePermissionsFromUserUseCase removePermissionsFromUserUseCase,
            ListRolesUseCase listRolesUseCase,
            GetRoleUseCase getRoleUseCase,
            CreateRoleUseCase createRoleUseCase,
            UpdateRoleUseCase updateRoleUseCase,
            DeleteRoleUseCase deleteRoleUseCase,
            ListRolePermissionsUseCase listRolePermissionsUseCase,
            AssignPermissionToRoleUseCase assignPermissionToRoleUseCase,
            RemovePermissionFromRoleUseCase removePermissionFromRoleUseCase,
            ListPermissionsUseCase listPermissionsUseCase,
            GetPermissionUseCase getPermissionUseCase,
            CreatePermissionUseCase createPermissionUseCase,
            UpdatePermissionUseCase updatePermissionUseCase,
            DeletePermissionUseCase deletePermissionUseCase
    ) {
        this.listUsersUseCase = listUsersUseCase;
        this.getUserUseCase = getUserUseCase;
        this.activateUserUseCase = activateUserUseCase;
        this.deactivateUserUseCase = deactivateUserUseCase;
        this.assignRolesToUserUseCase = assignRolesToUserUseCase;
        this.removeRolesFromUserUseCase = removeRolesFromUserUseCase;
        this.assignPermissionsToUserUseCase = assignPermissionsToUserUseCase;
        this.removePermissionsFromUserUseCase = removePermissionsFromUserUseCase;
        this.listRolesUseCase = listRolesUseCase;
        this.getRoleUseCase = getRoleUseCase;
        this.createRoleUseCase = createRoleUseCase;
        this.updateRoleUseCase = updateRoleUseCase;
        this.deleteRoleUseCase = deleteRoleUseCase;
        this.listRolePermissionsUseCase = listRolePermissionsUseCase;
        this.assignPermissionToRoleUseCase = assignPermissionToRoleUseCase;
        this.removePermissionFromRoleUseCase = removePermissionFromRoleUseCase;
        this.listPermissionsUseCase = listPermissionsUseCase;
        this.getPermissionUseCase = getPermissionUseCase;
        this.createPermissionUseCase = createPermissionUseCase;
        this.updatePermissionUseCase = updatePermissionUseCase;
        this.deletePermissionUseCase = deletePermissionUseCase;
    }

    @Override
    public ResponseEntity<PaginatedUsersResponse> listUsers(Integer page, Integer size) {
        int safePage = page != null ? page : 0;
        int safeSize = size != null ? size : 20;
        Page<User> users = listUsersUseCase.execute(safePage, safeSize);
        PaginatedUsersResponse response = new PaginatedUsersResponse()
                .items(users.getContent().stream().map(this::toUserResponse).toList())
                .page(toPageMeta(users, safePage, safeSize));
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<UserResponse> getUserById(UUID id) {
        return ResponseEntity.ok(toUserResponse(getUserUseCase.execute(id)));
    }

    @Override
    public ResponseEntity<UserResponse> activateUser(UUID id) {
        String actor = AdminAuditHelper.currentActor();
        return ResponseEntity.ok(toUserResponse(activateUserUseCase.execute(id, actor)));
    }

    @Override
    public ResponseEntity<UserResponse> deactivateUser(UUID id) {
        String actor = AdminAuditHelper.currentActor();
        return ResponseEntity.ok(toUserResponse(deactivateUserUseCase.execute(id, actor)));
    }

    @Override
    public ResponseEntity<UserResponse> assignRolesToUser(UUID id, AssignRolesRequest assignRolesRequest) {
        String actor = AdminAuditHelper.currentActor();
        Set<UUID> roleIds = assignRolesRequest.getRoleIds().stream().collect(Collectors.toSet());
        return ResponseEntity.ok(toUserResponse(assignRolesToUserUseCase.execute(id, roleIds, actor)));
    }

    @Override
    public ResponseEntity<UserResponse> removeRolesFromUser(UUID id, AssignRolesRequest assignRolesRequest) {
        String actor = AdminAuditHelper.currentActor();
        Set<UUID> roleIds = assignRolesRequest.getRoleIds().stream().collect(Collectors.toSet());
        return ResponseEntity.ok(toUserResponse(removeRolesFromUserUseCase.execute(id, roleIds, actor)));
    }

    @Override
    public ResponseEntity<UserResponse> assignPermissionsToUser(UUID id, AssignPermissionsRequest assignPermissionsRequest) {
        String actor = AdminAuditHelper.currentActor();
        Set<UUID> permissionIds = assignPermissionsRequest.getPermissionIds().stream().collect(Collectors.toSet());
        return ResponseEntity.ok(toUserResponse(assignPermissionsToUserUseCase.execute(id, permissionIds, actor)));
    }

    @Override
    public ResponseEntity<UserResponse> removePermissionsFromUser(UUID id, AssignPermissionsRequest assignPermissionsRequest) {
        String actor = AdminAuditHelper.currentActor();
        Set<UUID> permissionIds = assignPermissionsRequest.getPermissionIds().stream().collect(Collectors.toSet());
        return ResponseEntity.ok(toUserResponse(removePermissionsFromUserUseCase.execute(id, permissionIds, actor)));
    }

    @Override
    public ResponseEntity<PaginatedRolesResponse> listRoles() {
        int safePage = 0;
        int safeSize = 20;
        Page<Role> roles = listRolesUseCase.execute(safePage, safeSize);
        PaginatedRolesResponse response = new PaginatedRolesResponse()
                .items(roles.getContent().stream().map(this::toRoleResponse).toList())
                .page(toPageMeta(roles, safePage, safeSize));
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<List<RoleResponse>> listRolesByRoleType(String roleType) {
        List<Role> roles = listRolesUseCase.executeByRoleType(RoleType.valueOf(roleType));
        return ResponseEntity.ok(roles.stream().map(this::toRoleResponse).toList());
    }

    @Override
    public ResponseEntity<List<PermissionResponse>> listPermissionsByRoleType(String roleType) {
        List<Permission> permissions = listPermissionsUseCase.executeByRoleType(RoleType.valueOf(roleType));
        return ResponseEntity.ok(permissions.stream().map(this::toPermissionResponse).toList());
    }

    @Override
    public ResponseEntity<RoleResponse> createRole(CreateRoleRequest createRoleRequest) {
        String actor = AdminAuditHelper.currentActor();
        br.com.robson.authorization_server.domain.model.RoleType type = createRoleRequest.getType() != null
            ? br.com.robson.authorization_server.domain.model.RoleType.valueOf(createRoleRequest.getType().getValue())
            : null;
        Role role = createRoleUseCase.execute(createRoleRequest.getName(), type, createRoleRequest.getDescription(), actor);
        return ResponseEntity.status(HttpStatus.CREATED).body(toRoleResponse(role));
    }

    @Override
    public ResponseEntity<RoleResponse> getRoleById(UUID id) {
        return ResponseEntity.ok(toRoleResponse(getRoleUseCase.execute(id)));
    }

    @Override
    public ResponseEntity<RoleResponse> updateRole(UUID id, UpdateRoleRequest updateRoleRequest) {
        String actor = AdminAuditHelper.currentActor();
        br.com.robson.authorization_server.domain.model.RoleType type = updateRoleRequest.getType() != null
            ? br.com.robson.authorization_server.domain.model.RoleType.valueOf(updateRoleRequest.getType().getValue())
            : null;
        Role role = updateRoleUseCase.execute(id, updateRoleRequest.getName(), type, updateRoleRequest.getDescription(), actor);
        return ResponseEntity.ok(toRoleResponse(role));
    }

    @Override
    public ResponseEntity<Void> deleteRole(UUID id) {
        String actor = AdminAuditHelper.currentActor();
        deleteRoleUseCase.execute(id, actor);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<PaginatedPermissionsResponse> listRolePermissions(UUID id) {
        List<PermissionResponse> permissions = listRolePermissionsUseCase.execute(id).stream()
                .map(this::toPermissionResponse)
                .toList();
        PaginatedPermissionsResponse response = new PaginatedPermissionsResponse()
                .items(permissions)
                .page(new PageMeta().page(0).size(permissions.size()).totalElements((long) permissions.size()).totalPages(1));
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RoleResponse> assignPermissionToRole(UUID id, AssignPermissionsRequest assignPermissionsRequest) {
        String actor = AdminAuditHelper.currentActor();
        Set<UUID> permissionIds = assignPermissionsRequest.getPermissionIds().stream().collect(Collectors.toSet());
        Role role = assignPermissionToRoleUseCase.execute(id, permissionIds, actor);
        return ResponseEntity.ok(toRoleResponse(role));
    }

    @Override
    public ResponseEntity<RoleResponse> removePermissionFromRole(UUID id, AssignPermissionsRequest assignPermissionsRequest) {
        String actor = AdminAuditHelper.currentActor();
        Set<UUID> permissionIds = assignPermissionsRequest.getPermissionIds().stream().collect(Collectors.toSet());
        Role role = removePermissionFromRoleUseCase.execute(id, permissionIds, actor);
        return ResponseEntity.ok(toRoleResponse(role));
    }

    @Override
    public ResponseEntity<PaginatedPermissionsResponse> listPermissions() {
        int safePage = 0;
        int safeSize = 20;
        Page<Permission> permissions = listPermissionsUseCase.execute(safePage, safeSize);
        PaginatedPermissionsResponse response = new PaginatedPermissionsResponse()
                .items(permissions.getContent().stream().map(this::toPermissionResponse).toList())
                .page(toPageMeta(permissions, safePage, safeSize));
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<PermissionResponse> createPermission(CreatePermissionRequest createPermissionRequest) {
        String actor = AdminAuditHelper.currentActor();
        Permission permission = createPermissionUseCase.execute(
            createPermissionRequest.getName(),
            createPermissionRequest.getRoleType() != null ? createPermissionRequest.getRoleType().getValue() : null,
            createPermissionRequest.getDescription(),
            actor
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toPermissionResponse(permission));
    }

    @Override
    public ResponseEntity<PermissionResponse> getPermissionById(UUID id) {
        return ResponseEntity.ok(toPermissionResponse(getPermissionUseCase.execute(id)));
    }

    @Override
    public ResponseEntity<PermissionResponse> updatePermission(UUID id, UpdatePermissionRequest updatePermissionRequest) {
        String actor = AdminAuditHelper.currentActor();
        Permission permission = updatePermissionUseCase.execute(
            id,
            updatePermissionRequest.getName(),
            updatePermissionRequest.getRoleType() != null ? updatePermissionRequest.getRoleType().getValue() : null,
            updatePermissionRequest.getDescription(),
            actor
        );
        return ResponseEntity.ok(toPermissionResponse(permission));
    }

    @Override
    public ResponseEntity<Void> deletePermission(UUID id) {
        String actor = AdminAuditHelper.currentActor();
        deletePermissionUseCase.execute(id, actor);
        return ResponseEntity.noContent().build();
    }

    private UserResponse toUserResponse(User user) {
        return new UserResponse()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .enabled(user.isEnabled())
                .roles(user.getRoles().stream().map(this::toRoleResponse).toList())
                .permissions(user.getPermissions().stream().map(this::toPermissionResponse).toList());
    }

    private RoleResponse toRoleResponse(Role role) {
        List<PermissionResponse> permissions = role.getPermissions().stream()
            .map(this::toPermissionResponse)
            .toList();
        return new RoleResponse()
            .id(role.getId())
            .name(role.getName())
            .type(role.getType() != null
                ? br.com.robson.authorization_server.adapters.in.rest.dto.RoleType.fromValue(role.getType().name())
                : null)
            .description(role.getDescription())
            .permissions(permissions);
    }

    private PermissionResponse toPermissionResponse(Permission permission) {
        return new PermissionResponse()
                .id(permission.getId())
                .name(permission.getName())
            .roleType(permission.getRoleType() != null
                ? br.com.robson.authorization_server.adapters.in.rest.dto.RoleType.fromValue(permission.getRoleType().name())
                : null)
                .description(permission.getDescription());
    }

    private <T> PageMeta toPageMeta(Page<T> page, int pageNumber, int size) {
        return new PageMeta()
                .page(pageNumber)
                .size(size)
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages());
    }
}
