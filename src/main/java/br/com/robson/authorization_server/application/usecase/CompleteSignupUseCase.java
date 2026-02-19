package br.com.robson.authorization_server.application.usecase;

import java.time.Instant;

import br.com.robson.authorization_server.domain.model.PreSignupRequest;
import br.com.robson.authorization_server.domain.model.User;
import br.com.robson.authorization_server.domain.port.PreSignupRepositoryPort;
import br.com.robson.authorization_server.domain.port.UserRepositoryPort;
import br.com.robson.authorization_server.domain.service.TokenOneTimeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para completar cadastro.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompleteSignupUseCase {

    private final PreSignupRepositoryPort preSignupRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final TokenOneTimeService tokenOneTimeService;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public CompleteSignupResult execute(String token, String password, String fullName) {
        String tokenHash = tokenOneTimeService.hashToken(token);
        PreSignupRequest request = preSignupRepositoryPort.findByTokenHash(tokenHash)
                .orElseThrow(() -> new IllegalArgumentException("token_invalido"));

        if (request.getUsedAt() != null) {
            throw new IllegalArgumentException("token_usado");
        }
        if (tokenOneTimeService.isExpired(request.getExpiresAt())) {
            throw new IllegalArgumentException("token_expirado");
        }

        userRepositoryPort.findByUsername(request.getUsername()).ifPresent(user -> {
            throw new IllegalArgumentException("usuario_existente");
        });
        userRepositoryPort.findByEmail(request.getEmail()).ifPresent(user -> {
            throw new IllegalArgumentException("email_existente");
        });

        User created = userRepositoryPort.save(User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .fullName(fullName)
                .passwordHash(passwordEncoder.encode(password))
                .enabled(true)
                .build());

        request.setUsedAt(Instant.now());
        preSignupRepositoryPort.save(request);

        log.info("Cadastro concluído. userId={}, username={}", created.getId(), created.getUsername());
        return new CompleteSignupResult(created.getId(), "Cadastro concluído");
    }

    public record CompleteSignupResult(java.util.UUID userId, String message) {
    }
}
