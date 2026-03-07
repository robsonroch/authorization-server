package br.com.robson.authorization_server.adapters.out.persistence.mapper;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PreSignupRequestEntity;
import br.com.robson.authorization_server.domain.model.PreSignupRequest;
import org.springframework.stereotype.Component;

@Component
public class PreSignupMapperImpl implements PreSignupMapper {

    @Override
    public PreSignupRequestEntity toEntity(PreSignupRequest request) {
        if (request == null) {
            return null;
        }
        PreSignupRequestEntity entity = new PreSignupRequestEntity();
        entity.setRequestId(request.getRequestId());
        entity.setUsername(request.getUsername());
        entity.setEmail(request.getEmail());
        entity.setTokenHash(request.getTokenHash());
        entity.setExpiresAt(request.getExpiresAt());
        entity.setUsedAt(request.getUsedAt());
        return entity;
    }

    @Override
    public PreSignupRequest toDomain(PreSignupRequestEntity entity) {
        if (entity == null) {
            return null;
        }
        return PreSignupRequest.builder()
                .requestId(entity.getRequestId())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .tokenHash(entity.getTokenHash())
                .expiresAt(entity.getExpiresAt())
                .usedAt(entity.getUsedAt())
                .build();
    }
}
