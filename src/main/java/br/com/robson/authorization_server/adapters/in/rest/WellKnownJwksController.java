package br.com.robson.authorization_server.adapters.in.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Alias para o JWKS no endpoint exigido: /.well-known/jwks.json
 *
 * O Spring Authorization Server expõe o JWKS em /oauth2/jwks por padrão.
 * Aqui apenas redirecionamos para manter o contrato desejado.
 */
@RestController
public class WellKnownJwksController {

    @GetMapping("/.well-known/jwks.json")
    public ResponseEntity<Void> jwksAlias() {
        return ResponseEntity.status(HttpStatus.FOUND)
                .header("Location", "/authorization-server/oauth2/jwks")
                .build();
    }
}
