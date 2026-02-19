package br.com.robson.authorization_server.domain.model;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;

/**
 * Modelo de domínio de usuário.
 */
@Data
@Builder
public class User {

    private UUID id;
    private String username;
    private String email;
    private String fullName;
    private String passwordHash;
    private boolean enabled;
    @Builder.Default
    private Set<Role> roles = new HashSet<>();
    @Builder.Default
    private Set<Permission> permissions = new HashSet<>();
}
