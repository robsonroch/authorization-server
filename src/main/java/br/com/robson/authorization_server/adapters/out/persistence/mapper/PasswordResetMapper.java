package br.com.robson.authorization_server.adapters.out.persistence.mapper;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PasswordResetRequestEntity;
import br.com.robson.authorization_server.domain.model.PasswordResetRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PasswordResetMapper {

    @org.mapstruct.Mapping(target = "createdAt", ignore = true)
    @org.mapstruct.Mapping(target = "updatedAt", ignore = true)
    PasswordResetRequestEntity toEntity(PasswordResetRequest request);

    PasswordResetRequest toDomain(PasswordResetRequestEntity entity);
}
