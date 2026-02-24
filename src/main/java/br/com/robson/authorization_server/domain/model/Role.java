package br.com.robson.authorization_server.domain.model;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

/**
 * Modelo de domínio de role.
 */
@Data
@Builder
public class Role {

    private UUID id;
    private String name;
    @Builder.Default
    private Set<Permission> permissions = new HashSet<>();
}
