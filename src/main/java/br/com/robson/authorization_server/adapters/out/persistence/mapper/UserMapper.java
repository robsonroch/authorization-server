package br.com.robson.authorization_server.adapters.out.persistence.mapper;

import br.com.robson.authorization_server.adapters.out.persistence.entity.UserEntity;
import br.com.robson.authorization_server.domain.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "permissions", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    UserEntity toEntity(User user);

    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "permissions", ignore = true)
    User toDomain(UserEntity entity);
}
