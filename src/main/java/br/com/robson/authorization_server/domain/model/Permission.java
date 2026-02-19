package br.com.robson.authorization_server.domain.model;

import java.util.UUID;

import lombok.Builder;
import lombok.Data;

/**
 * Modelo de domínio de permissão.
 */
@Data
@Builder
public class Permission {

    private UUID id;
    private String name;
}
