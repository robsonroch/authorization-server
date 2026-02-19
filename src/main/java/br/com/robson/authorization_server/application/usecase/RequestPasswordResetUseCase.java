package br.com.robson.authorization_server.application.usecase;

import java.time.Instant;
import java.util.List;

import br.com.robson.authorization_server.adapters.out.feign.dto.EmailHtmlElemento;
import br.com.robson.authorization_server.adapters.out.feign.dto.EmailRequest;
import br.com.robson.authorization_server.domain.model.PasswordResetRequest;
import br.com.robson.authorization_server.domain.port.MailServicePort;
import br.com.robson.authorization_server.domain.port.PasswordResetRepositoryPort;
import br.com.robson.authorization_server.domain.port.UserRepositoryPort;
import br.com.robson.authorization_server.domain.service.TokenOneTimeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Caso de uso para solicitar reset de senha.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RequestPasswordResetUseCase {

    private final PasswordResetRepositoryPort passwordResetRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final MailServicePort mailServicePort;
    private final TokenOneTimeService tokenOneTimeService;

    @Transactional
    public GenericMessage execute(String email) {
        userRepositoryPort.findByEmail(email).ifPresent(user -> {
            String token = tokenOneTimeService.generateToken();
            String tokenHash = tokenOneTimeService.hashToken(token);
            Instant expiresAt = tokenOneTimeService.defaultExpiresAt();

            PasswordResetRequest request = PasswordResetRequest.builder()
                    .email(email)
                    .tokenHash(tokenHash)
                    .expiresAt(expiresAt)
                    .build();
            PasswordResetRequest saved = passwordResetRepositoryPort.save(request);

                EmailRequest emailRequest = EmailRequest.builder()
                    .destino(email)
                    .nomeUsuario(user.getUsername())
                    .sistemaOrigem("authorization-server")
                    .conteudoHtml(List.of(
                        new EmailHtmlElemento("p", "Use este token para resetar sua senha:"),
                        new EmailHtmlElemento("strong", token)
                    ))
                    .build();
                mailServicePort.sendEmail(emailRequest);

            log.info("Reset de senha solicitado. requestId={}, email={}", saved.getRequestId(), email);
        });

        return new GenericMessage("Se o email existir, enviaremos instruções de reset.");
    }

    public record GenericMessage(String message) {
    }
}
