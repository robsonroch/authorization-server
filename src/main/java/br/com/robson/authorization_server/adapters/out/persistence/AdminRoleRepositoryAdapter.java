package br.com.robson.authorization_server.adapters.out.persistence;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PermissionEntity;
import br.com.robson.authorization_server.adapters.out.persistence.entity.RoleEntity;
import br.com.robson.authorization_server.adapters.out.persistence.repository.PermissionJpaRepository;
import br.com.robson.authorization_server.adapters.out.persistence.repository.RoleJpaRepository;
import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.model.RoleType;
import br.com.robson.authorization_server.domain.port.RoleAdminPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class AdminRoleRepositoryAdapter implements RoleAdminPort {

    private final RoleJpaRepository roleJpaRepository;
    private final PermissionJpaRepository permissionJpaRepository;

    @Override
    public Page<Role> listRoles(int page, int size) {
        return roleJpaRepository.findAll(PageRequest.of(page, size))
            .map(this::toDomainWithPermissions);
    }

    @Override
    public java.util.List<Role> listRolesByType(RoleType roleType) {
        String type = roleType != null ? roleType.name() : null;
        if (type == null) {
            return roleJpaRepository.findAll(PageRequest.of(0, Integer.MAX_VALUE))
                .map(this::toDomainWithPermissions)
                .getContent();
        }
        return roleJpaRepository.findAllByType(type, PageRequest.of(0, Integer.MAX_VALUE))
            .map(this::toDomainWithPermissions)
            .getContent();
    }

    @Override
    public Optional<Role> findById(UUID id) {
        return roleJpaRepository.findWithPermissionsById(id).map(this::toDomainWithPermissions);
    }

    @Override
    public Optional<Role> findByName(String name) {
        return roleJpaRepository.findByName(name).map(this::toDomain);
    }

    @Override
    @Transactional
    public Role create(String name, RoleType type, String description) {
        RoleEntity entity = new RoleEntity();
        entity.setName(name);
        entity.setType(type != null ? type.name() : null);
        entity.setDescription(description);
        return toDomain(roleJpaRepository.save(entity));
    }

    @Override
    @Transactional
    public Role update(UUID id, String name, RoleType type, String description) {
        RoleEntity entity = roleJpaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("role_nao_encontrada"));
        entity.setName(name);
        entity.setType(type != null ? type.name() : null);
        entity.setDescription(description);
        return toDomain(roleJpaRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        RoleEntity entity = roleJpaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("role_nao_encontrada"));
        roleJpaRepository.delete(entity);
    }

    @Override
        public Set<Permission> listPermissions(UUID roleId) {
        RoleEntity role = roleJpaRepository.findWithPermissionsById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("role_nao_encontrada"));
        return role.getPermissions().stream()
            .map(permission -> Permission.builder()
                .id(permission.getId())
                .name(permission.getName())
                    .roleType(permission.getRoleType() != null
                            ? RoleType.valueOf(permission.getRoleType())
                            : null)
                .description(permission.getDescription())
                .build())
                .collect(Collectors.toSet());
    }

    @Override
    @Transactional
    public Role assignPermissions(UUID roleId, Set<UUID> permissionIds) {
        RoleEntity role = roleJpaRepository.findWithPermissionsById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("role_nao_encontrada"));
        Set<PermissionEntity> permissions = permissionJpaRepository.findAllById(permissionIds).stream().collect(Collectors.toSet());
        role.getPermissions().addAll(permissions);
        return toDomainWithPermissions(roleJpaRepository.save(role));
    }

    @Override
    @Transactional
    public Role removePermissions(UUID roleId, Set<UUID> permissionIds) {
        RoleEntity role = roleJpaRepository.findWithPermissionsById(roleId)
                .orElseThrow(() -> new IllegalArgumentException("role_nao_encontrada"));
        role.getPermissions().removeIf(permission -> permissionIds.contains(permission.getId()));
        return toDomainWithPermissions(roleJpaRepository.save(role));
    }

    @Override
    public long countRolesWithPermission(UUID permissionId) {
        return roleJpaRepository.countByPermissions_Id(permissionId);
    }

    private Role toDomain(RoleEntity entity) {
        RoleType type = entity.getType() != null ? RoleType.valueOf(entity.getType()) : null;
        return Role.builder()
                .id(entity.getId())
                .name(entity.getName())
                .type(type)
                .description(entity.getDescription())
                .build();
    }

    private Role toDomainWithPermissions(RoleEntity entity) {
        Role role = toDomain(entity);
        Set<Permission> permissions = entity.getPermissions().stream()
            .map(permission -> Permission.builder()
                .id(permission.getId())
                .name(permission.getName())
                .roleType(permission.getRoleType() != null
                        ? RoleType.valueOf(permission.getRoleType())
                        : null)
                .description(permission.getDescription())
                .build())
                .collect(Collectors.toSet());
        role.setPermissions(permissions);
        return role;
    }
}
