package br.com.robson.authorization_server.application.usecase;

import java.time.Instant;

import java.util.List;

import br.com.robson.authorization_server.adapters.out.feign.dto.EmailHtmlElemento;
import br.com.robson.authorization_server.adapters.out.feign.dto.EmailRequest;
import br.com.robson.authorization_server.domain.model.PreSignupRequest;
import br.com.robson.authorization_server.domain.port.MailServicePort;
import br.com.robson.authorization_server.domain.port.PreSignupRepositoryPort;
import br.com.robson.authorization_server.domain.port.UserRepositoryPort;
import br.com.robson.authorization_server.domain.service.TokenOneTimeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para pré-cadastro.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PreSignupUseCase {

    private final PreSignupRepositoryPort preSignupRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final MailServicePort mailServicePort;
    private final TokenOneTimeService tokenOneTimeService;

    @Transactional
    public PreSignupResult execute(String username, String email) {
        boolean alreadyExists = userRepositoryPort.findByUsername(username).isPresent()
                || userRepositoryPort.findByEmail(email).isPresent();

        String token = tokenOneTimeService.generateToken();
        String tokenHash = tokenOneTimeService.hashToken(token);
        Instant expiresAt = tokenOneTimeService.defaultExpiresAt();

        if (!alreadyExists) {
            PreSignupRequest request = PreSignupRequest.builder()
                    .username(username)
                    .email(email)
                    .tokenHash(tokenHash)
                    .expiresAt(expiresAt)
                    .build();
            PreSignupRequest saved = preSignupRepositoryPort.save(request);

                EmailRequest emailRequest = EmailRequest.builder()
                    .destino(email)
                    .nomeUsuario(username)
                    .sistemaOrigem("authorization-server")
                    .conteudoHtml(List.of(
                        new EmailHtmlElemento("p", "Use este token para completar o cadastro:"),
                        new EmailHtmlElemento("strong", token)
                    ))
                    .build();
                mailServicePort.sendEmail(emailRequest);

            log.info("Pré-cadastro criado. requestId={}, username={}, email={}",
                    saved.getRequestId(), username, email);

            return new PreSignupResult(saved.getRequestId(), "Pré-cadastro iniciado");
        }

        log.info("Pré-cadastro ignorado (usuário já existe). username={}, email={}", username, email);
        return new PreSignupResult(null, "Pré-cadastro iniciado");
    }

    public record PreSignupResult(java.util.UUID requestId, String message) {
    }
}
