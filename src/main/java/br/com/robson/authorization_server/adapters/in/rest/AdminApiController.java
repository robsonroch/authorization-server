package br.com.robson.authorization_server.adapters.in.rest;

import br.com.robson.authorization_server.adapters.in.rest.api.AdminApi;
import br.com.robson.authorization_server.adapters.in.rest.dto.AdminCreateUserRequest;
import br.com.robson.authorization_server.adapters.in.rest.dto.AdminCreateUserResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * Adapter REST para endpoints administrativos (DEV). 
 *
 * Nesta fase, o método é stub e retorna 501 NOT IMPLEMENTED.
 */
@RestController
public class AdminApiController implements AdminApi {

    private static final Logger log = LoggerFactory.getLogger(AdminApiController.class);

    @Override
    public ResponseEntity<AdminCreateUserResponse> createUserAdmin(AdminCreateUserRequest adminCreateUserRequest) {
        log.warn("Stub createUserAdmin chamado (fase 2)");
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}
