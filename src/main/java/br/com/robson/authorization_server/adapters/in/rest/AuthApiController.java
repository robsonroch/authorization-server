package br.com.robson.authorization_server.adapters.in.rest;

import br.com.robson.authorization_server.adapters.in.rest.api.AuthApi;
import br.com.robson.authorization_server.adapters.in.rest.dto.ChangePasswordRequest;
import br.com.robson.authorization_server.adapters.in.rest.dto.CompletePasswordResetRequest;
import br.com.robson.authorization_server.adapters.in.rest.dto.CompleteSignupRequest;
import br.com.robson.authorization_server.adapters.in.rest.dto.CompleteSignupResponse;
import br.com.robson.authorization_server.adapters.in.rest.dto.GenericMessageResponse;
import br.com.robson.authorization_server.adapters.in.rest.dto.LoginRequest;
import br.com.robson.authorization_server.adapters.in.rest.dto.PasswordResetRequest;
import br.com.robson.authorization_server.adapters.in.rest.dto.PreSignupRequest;
import br.com.robson.authorization_server.adapters.in.rest.dto.PreSignupResponse;
import br.com.robson.authorization_server.adapters.in.rest.dto.TokenResponse;
import br.com.robson.authorization_server.adapters.in.rest.dto.TokenValidationResponse;
import br.com.robson.authorization_server.application.usecase.CompletePasswordResetUseCase;
import br.com.robson.authorization_server.application.usecase.CompleteSignupUseCase;
import br.com.robson.authorization_server.application.usecase.LoginUseCase;
import br.com.robson.authorization_server.application.usecase.PreSignupUseCase;
import br.com.robson.authorization_server.application.usecase.RequestPasswordResetUseCase;
import br.com.robson.authorization_server.application.usecase.ValidatePasswordResetTokenUseCase;
import br.com.robson.authorization_server.application.usecase.ValidatePreSignupTokenUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * Adapter REST que implementa o contrato OpenAPI (fase 2). 
 *
 * Nesta fase, os métodos são stubs e retornam 501 NOT IMPLEMENTED,
 * apenas para garantir que o build compile com base no contrato.
 */
@RestController
public class AuthApiController implements AuthApi {

    private static final Logger log = LoggerFactory.getLogger(AuthApiController.class);

    private final PreSignupUseCase preSignupUseCase;
    private final ValidatePreSignupTokenUseCase validatePreSignupTokenUseCase;
    private final CompleteSignupUseCase completeSignupUseCase;
    private final RequestPasswordResetUseCase requestPasswordResetUseCase;
    private final ValidatePasswordResetTokenUseCase validatePasswordResetTokenUseCase;
    private final CompletePasswordResetUseCase completePasswordResetUseCase;
    private final LoginUseCase loginUseCase;

    public AuthApiController(
            PreSignupUseCase preSignupUseCase,
            ValidatePreSignupTokenUseCase validatePreSignupTokenUseCase,
            CompleteSignupUseCase completeSignupUseCase,
            RequestPasswordResetUseCase requestPasswordResetUseCase,
            ValidatePasswordResetTokenUseCase validatePasswordResetTokenUseCase,
            CompletePasswordResetUseCase completePasswordResetUseCase,
            LoginUseCase loginUseCase
    ) {
        this.preSignupUseCase = preSignupUseCase;
        this.validatePreSignupTokenUseCase = validatePreSignupTokenUseCase;
        this.completeSignupUseCase = completeSignupUseCase;
        this.requestPasswordResetUseCase = requestPasswordResetUseCase;
        this.validatePasswordResetTokenUseCase = validatePasswordResetTokenUseCase;
        this.completePasswordResetUseCase = completePasswordResetUseCase;
        this.loginUseCase = loginUseCase;
    }

    @Override
    public ResponseEntity<PreSignupResponse> preSignup(PreSignupRequest preSignupRequest) {
        PreSignupUseCase.PreSignupResult result = preSignupUseCase.execute(
            preSignupRequest.getUsername(), preSignupRequest.getEmail());

        PreSignupResponse response = new PreSignupResponse()
            .requestId(result.requestId())
            .message(result.message());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @Override
    public ResponseEntity<TokenValidationResponse> validatePreSignup(String token) {
        ValidatePreSignupTokenUseCase.TokenValidationResult result = validatePreSignupTokenUseCase.execute(token);
        TokenValidationResponse response = new TokenValidationResponse()
                .valid(result.valid())
                .reason(result.reason());
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<CompleteSignupResponse> completeSignup(CompleteSignupRequest completeSignupRequest) {
        try {
            CompleteSignupUseCase.CompleteSignupResult result = completeSignupUseCase.execute(
                    completeSignupRequest.getToken(),
                    completeSignupRequest.getPassword(),
                    completeSignupRequest.getFullName());
            CompleteSignupResponse response = new CompleteSignupResponse()
                    .userId(result.userId())
                    .message(result.message());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException ex) {
            log.warn("Falha ao completar signup: {}", ex.getMessage());
            CompleteSignupResponse response = new CompleteSignupResponse()
                    .message(ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @Override
    public ResponseEntity<GenericMessageResponse> requestPasswordReset(PasswordResetRequest passwordResetRequest) {
        RequestPasswordResetUseCase.GenericMessage result = requestPasswordResetUseCase.execute(passwordResetRequest.getEmail());
        GenericMessageResponse response = new GenericMessageResponse().message(result.message());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @Override
    public ResponseEntity<TokenValidationResponse> validatePasswordReset(String token) {
        ValidatePasswordResetTokenUseCase.TokenValidationResult result = validatePasswordResetTokenUseCase.execute(token);
        TokenValidationResponse response = new TokenValidationResponse()
                .valid(result.valid())
                .reason(result.reason());
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GenericMessageResponse> completePasswordReset(CompletePasswordResetRequest completePasswordResetRequest) {
        try {
            CompletePasswordResetUseCase.GenericMessage result = completePasswordResetUseCase.execute(
                    completePasswordResetRequest.getToken(),
                    completePasswordResetRequest.getNewPassword());
            GenericMessageResponse response = new GenericMessageResponse().message(result.message());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException ex) {
            log.warn("Falha no reset de senha: {}", ex.getMessage());
            GenericMessageResponse response = new GenericMessageResponse().message(ex.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @Override
    public ResponseEntity<GenericMessageResponse> changePassword(ChangePasswordRequest changePasswordRequest) {
        log.warn("changePassword ainda não implementado (fase 6)");
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    @Override
    public ResponseEntity<TokenResponse> login(LoginRequest loginRequest) {
        try {
            LoginUseCase.TokenResult result = loginUseCase.execute(
                    loginRequest.getUsername(),
                    loginRequest.getPassword());

            TokenResponse response = new TokenResponse()
                    .accessToken(result.accessToken())
                    .refreshToken(result.refreshToken())
                    .expiresIn(result.expiresIn())
                    .tokenType("Bearer");
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            log.warn("Falha no login: {}", ex.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
