package br.com.robson.authorization_server.adapters.out.persistence;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PermissionEntity;
import br.com.robson.authorization_server.adapters.out.persistence.entity.RoleEntity;
import br.com.robson.authorization_server.adapters.out.persistence.entity.UserEntity;
import br.com.robson.authorization_server.adapters.out.persistence.repository.PermissionJpaRepository;
import br.com.robson.authorization_server.adapters.out.persistence.repository.RoleJpaRepository;
import br.com.robson.authorization_server.adapters.out.persistence.repository.UserJpaRepository;
import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.model.RoleType;
import br.com.robson.authorization_server.domain.model.User;
import br.com.robson.authorization_server.domain.port.UserAdminPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class AdminUserRepositoryAdapter implements UserAdminPort {

    private final UserJpaRepository userJpaRepository;
    private final RoleJpaRepository roleJpaRepository;
    private final PermissionJpaRepository permissionJpaRepository;

    @Override
    public Page<User> listUsers(int page, int size) {
        return userJpaRepository.findAll(PageRequest.of(page, size))
                .map(this::toDomain);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return userJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    @Transactional
    public User activate(UUID id) {
        UserEntity entity = getUser(id);
        entity.setEnabled(true);
        return toDomain(userJpaRepository.save(entity));
    }

    @Override
    @Transactional
    public User deactivate(UUID id) {
        UserEntity entity = getUser(id);
        entity.setEnabled(false);
        return toDomain(userJpaRepository.save(entity));
    }

    @Override
    @Transactional
    public User assignRoles(UUID id, Set<UUID> roleIds) {
        UserEntity user = getUser(id);
        Set<RoleEntity> roles = roleJpaRepository.findAllById(roleIds).stream().collect(Collectors.toSet());
        user.getRoles().addAll(roles);
        return toDomain(userJpaRepository.save(user));
    }

    @Override
    @Transactional
    public User removeRoles(UUID id, Set<UUID> roleIds) {
        UserEntity user = getUser(id);
        user.getRoles().removeIf(role -> roleIds.contains(role.getId()));
        return toDomain(userJpaRepository.save(user));
    }

    @Override
    @Transactional
    public User assignPermissions(UUID id, Set<UUID> permissionIds) {
        UserEntity user = getUser(id);
        Set<PermissionEntity> permissions = permissionJpaRepository.findAllById(permissionIds).stream().collect(Collectors.toSet());
        user.getPermissions().addAll(permissions);
        return toDomain(userJpaRepository.save(user));
    }

    @Override
    @Transactional
    public User removePermissions(UUID id, Set<UUID> permissionIds) {
        UserEntity user = getUser(id);
        user.getPermissions().removeIf(permission -> permissionIds.contains(permission.getId()));
        return toDomain(userJpaRepository.save(user));
    }

    @Override
    public long countEnabledUsersWithRoleName(String roleName) {
        return userJpaRepository.countByEnabledTrueAndRoles_Name(roleName);
    }

    @Override
    public long countEnabledUsersWithRoleId(UUID roleId) {
        return userJpaRepository.countByEnabledTrueAndRoles_Id(roleId);
    }

    private UserEntity getUser(UUID id) {
        return userJpaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("usuario_nao_encontrado"));
    }

    private User toDomain(UserEntity entity) {
        User user = User.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .fullName(entity.getFullName())
                .passwordHash(entity.getPasswordHash())
                .enabled(entity.isEnabled())
                .build();

        Set<Role> roles = entity.getRoles().stream()
            .map(role -> Role.builder()
                .id(role.getId())
                .name(role.getName())
                .type(role.getType() != null ? RoleType.valueOf(role.getType()) : null)
                .description(role.getDescription())
                .build())
                .collect(Collectors.toSet());

        Set<Permission> directPermissions = entity.getPermissions().stream()
            .map(permission -> Permission.builder()
                .id(permission.getId())
                .name(permission.getName())
                .roleType(permission.getRoleType() != null
                    ? RoleType.valueOf(permission.getRoleType())
                    : null)
                .description(permission.getDescription())
                .build())
                .collect(Collectors.toSet());

        Set<Permission> rolePermissions = entity.getRoles().stream()
                .flatMap(role -> role.getPermissions().stream())
            .map(permission -> Permission.builder()
                .id(permission.getId())
                .name(permission.getName())
                .roleType(permission.getRoleType() != null
                    ? RoleType.valueOf(permission.getRoleType())
                    : null)
                .description(permission.getDescription())
                .build())
                .collect(Collectors.toSet());

        directPermissions.addAll(rolePermissions);
        user.setRoles(roles);
        user.setPermissions(directPermissions);
        return user;
    }
}
