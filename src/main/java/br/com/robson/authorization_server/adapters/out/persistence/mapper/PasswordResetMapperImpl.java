package br.com.robson.authorization_server.adapters.out.persistence.mapper;

import br.com.robson.authorization_server.adapters.out.persistence.entity.PasswordResetRequestEntity;
import br.com.robson.authorization_server.domain.model.PasswordResetRequest;
import org.springframework.stereotype.Component;

@Component
public class PasswordResetMapperImpl implements PasswordResetMapper {

    @Override
    public PasswordResetRequestEntity toEntity(PasswordResetRequest request) {
        if (request == null) {
            return null;
        }
        PasswordResetRequestEntity entity = new PasswordResetRequestEntity();
        entity.setRequestId(request.getRequestId());
        entity.setEmail(request.getEmail());
        entity.setTokenHash(request.getTokenHash());
        entity.setExpiresAt(request.getExpiresAt());
        entity.setUsedAt(request.getUsedAt());
        return entity;
    }

    @Override
    public PasswordResetRequest toDomain(PasswordResetRequestEntity entity) {
        if (entity == null) {
            return null;
        }
        return PasswordResetRequest.builder()
                .requestId(entity.getRequestId())
                .email(entity.getEmail())
                .tokenHash(entity.getTokenHash())
                .expiresAt(entity.getExpiresAt())
                .usedAt(entity.getUsedAt())
                .build();
    }
}
