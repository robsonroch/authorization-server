package br.com.robson.authorization_server.adapters.out.persistence;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.robson.authorization_server.adapters.out.persistence.mapper.UserMapper;
import br.com.robson.authorization_server.adapters.out.persistence.repository.UserJpaRepository;
import br.com.robson.authorization_server.domain.model.Permission;
import br.com.robson.authorization_server.domain.model.Role;
import br.com.robson.authorization_server.domain.model.RoleType;
import br.com.robson.authorization_server.domain.model.User;
import br.com.robson.authorization_server.domain.port.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Adapter de persistência para usuários (fase 3).
 */
@Repository
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    @Override
    public Optional<User> findById(UUID id) {
        return userJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userJpaRepository.findByUsername(username).map(this::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email).map(this::toDomain);
    }

    @Override
    public User save(User user) {
        if (user.getId() != null) {
            return userJpaRepository.findById(user.getId())
                    .map(existing -> {
                        existing.setUsername(user.getUsername());
                        existing.setEmail(user.getEmail());
                        existing.setFullName(user.getFullName());
                        existing.setPasswordHash(user.getPasswordHash());
                        existing.setEnabled(user.isEnabled());
                        return toDomain(userJpaRepository.save(existing));
                    })
                    .orElseGet(() -> toDomain(userJpaRepository.save(userMapper.toEntity(user))));
        }

        return toDomain(userJpaRepository.save(userMapper.toEntity(user)));
    }

    private User toDomain(br.com.robson.authorization_server.adapters.out.persistence.entity.UserEntity entity) {
        User user = userMapper.toDomain(entity);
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
                    ? br.com.robson.authorization_server.domain.model.RoleType.valueOf(permission.getRoleType())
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
                    ? br.com.robson.authorization_server.domain.model.RoleType.valueOf(permission.getRoleType())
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
