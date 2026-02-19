package br.com.robson.authorization_server.application.usecase;

import br.com.robson.authorization_server.domain.model.PreSignupRequest;
import br.com.robson.authorization_server.domain.port.PreSignupRepositoryPort;
import br.com.robson.authorization_server.domain.service.TokenOneTimeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Caso de uso para validação de token de pré-cadastro.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ValidatePreSignupTokenUseCase {

    private final PreSignupRepositoryPort preSignupRepositoryPort;
    private final TokenOneTimeService tokenOneTimeService;

    public TokenValidationResult execute(String token) {
        String tokenHash = tokenOneTimeService.hashToken(token);
        return preSignupRepositoryPort.findByTokenHash(tokenHash)
                .map(this::validate)
                .orElse(TokenValidationResult.invalid("token_invalido"));
    }

    private TokenValidationResult validate(PreSignupRequest request) {
        if (request.getUsedAt() != null) {
            return TokenValidationResult.invalid("token_usado");
        }
        if (tokenOneTimeService.isExpired(request.getExpiresAt())) {
            return TokenValidationResult.invalid("token_expirado");
        }
        log.info("Token pré-cadastro válido. requestId={}", request.getRequestId());
        return TokenValidationResult.validResult();
    }

    public record TokenValidationResult(boolean valid, String reason) {
        public static TokenValidationResult validResult() {
            return new TokenValidationResult(true, null);
        }

        public static TokenValidationResult invalid(String reason) {
            return new TokenValidationResult(false, reason);
        }
    }
}
