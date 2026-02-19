package br.com.robson.authorization_server.adapters.out.persistence.mapper;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PreSignupRequestEntity;
import br.com.robson.authorization_server.domain.model.PreSignupRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PreSignupMapper {

    @org.mapstruct.Mapping(target = "createdAt", ignore = true)
    @org.mapstruct.Mapping(target = "updatedAt", ignore = true)
    PreSignupRequestEntity toEntity(PreSignupRequest request);

    PreSignupRequest toDomain(PreSignupRequestEntity entity);
}
