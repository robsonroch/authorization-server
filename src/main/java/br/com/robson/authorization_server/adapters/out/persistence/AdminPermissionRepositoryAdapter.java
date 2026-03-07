package br.com.robson.authorization_server.adapters.out.persistence;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PermissionEntity;
import br.com.robson.authorization_server.adapters.out.persistence.repository.PermissionJpaRepository;
import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.model.RoleType;
import br.com.robson.authorization_server.domain.port.PermissionAdminPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class AdminPermissionRepositoryAdapter implements PermissionAdminPort {

    private final PermissionJpaRepository permissionJpaRepository;

    @Override
    public Page<Permission> listPermissions(int page, int size) {
        return permissionJpaRepository.findAll(PageRequest.of(page, size))
                .map(this::toDomain);
    }

    @Override
    public java.util.List<Permission> listPermissionsByRoleType(RoleType roleType) {
        if (roleType == null) {
            return permissionJpaRepository.findAll().stream()
                    .map(this::toDomain)
                    .toList();
        }
        return permissionJpaRepository.findAllByRoleType(roleType.name(), PageRequest.of(0, Integer.MAX_VALUE))
                .map(this::toDomain)
                .getContent();
    }

    @Override
    public Optional<Permission> findById(UUID id) {
        return permissionJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Permission> findByName(String name) {
        return permissionJpaRepository.findByName(name).map(this::toDomain);
    }

    @Override
    @Transactional
    public Permission create(String name, String roleType, String description) {
        PermissionEntity entity = new PermissionEntity();
        entity.setName(name);
        entity.setRoleType(roleType);
        entity.setDescription(description);
        return toDomain(permissionJpaRepository.save(entity));
    }

    @Override
    @Transactional
    public Permission update(UUID id, String name, String roleType, String description) {
        PermissionEntity entity = permissionJpaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("permission_nao_encontrada"));
        entity.setName(name);
        entity.setRoleType(roleType);
        entity.setDescription(description);
        return toDomain(permissionJpaRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        PermissionEntity entity = permissionJpaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("permission_nao_encontrada"));
        permissionJpaRepository.delete(entity);
    }

    private Permission toDomain(PermissionEntity entity) {
        RoleType roleType = entity.getRoleType() != null ? RoleType.valueOf(entity.getRoleType()) : null;
        return Permission.builder()
                .id(entity.getId())
                .name(entity.getName())
                .roleType(roleType)
                .description(entity.getDescription())
                .build();
    }
}
