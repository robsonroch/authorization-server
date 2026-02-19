package br.com.robson.authorization_server.application.usecase;

import java.time.Instant;

import br.com.robson.authorization_server.domain.model.PasswordResetRequest;
import br.com.robson.authorization_server.domain.model.User;
import br.com.robson.authorization_server.domain.port.PasswordResetRepositoryPort;
import br.com.robson.authorization_server.domain.port.UserRepositoryPort;
import br.com.robson.authorization_server.domain.service.TokenOneTimeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para concluir reset de senha.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompletePasswordResetUseCase {

    private final PasswordResetRepositoryPort passwordResetRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final TokenOneTimeService tokenOneTimeService;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public GenericMessage execute(String token, String newPassword) {
        String tokenHash = tokenOneTimeService.hashToken(token);
        PasswordResetRequest request = passwordResetRepositoryPort.findByTokenHash(tokenHash)
                .orElseThrow(() -> new IllegalArgumentException("token_invalido"));

        if (request.getUsedAt() != null) {
            throw new IllegalArgumentException("token_usado");
        }
        if (tokenOneTimeService.isExpired(request.getExpiresAt())) {
            throw new IllegalArgumentException("token_expirado");
        }

        User user = userRepositoryPort.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("usuario_nao_encontrado"));

        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepositoryPort.save(user);

        request.setUsedAt(Instant.now());
        passwordResetRepositoryPort.save(request);

        log.info("Senha resetada com sucesso. userId={}, email={}", user.getId(), user.getEmail());
        return new GenericMessage("Senha alterada");
    }

    public record GenericMessage(String message) {
    }
}
