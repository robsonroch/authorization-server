package br.com.robson.authorization_server.adapters.out.persistence.mapper;

import br.com.robson.authorization_server.adapters.out.persistence.entity.UserEntity;
import br.com.robson.authorization_server.domain.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserEntity toEntity(User user) {
        if (user == null) {
            return null;
        }
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setUsername(user.getUsername());
        entity.setEmail(user.getEmail());
        entity.setFullName(user.getFullName());
        entity.setPasswordHash(user.getPasswordHash());
        entity.setEnabled(user.isEnabled());
        return entity;
    }

    @Override
    public User toDomain(UserEntity entity) {
        if (entity == null) {
            return null;
        }
        return User.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .fullName(entity.getFullName())
                .passwordHash(entity.getPasswordHash())
                .enabled(entity.isEnabled())
                .build();
    }
}
