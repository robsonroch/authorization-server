package br.com.robson.authorization_server.application.usecase.admin;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Helper simples para recuperar o ator atual (sub/username).
 */
public final class AdminAuditHelper {

    private AdminAuditHelper() {
    }

    public static String currentActor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return "unknown";
        }
        return authentication.getName();
    }
}
