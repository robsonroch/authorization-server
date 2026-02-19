package br.com.robson.authorization_server.adapters.out.feign;

import br.com.robson.authorization_server.adapters.out.feign.dto.EmailRequest;
import br.com.robson.authorization_server.domain.port.MailServicePort;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Adapter de envio de emails via Feign + Resilience4j.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MailServiceAdapter implements MailServicePort {

    private final MailServiceClient mailServiceClient;

    @Override
    @Retry(name = "mailService")
    @CircuitBreaker(name = "mailService", fallbackMethod = "fallbackSendEmail")
    public void sendEmail(EmailRequest request) {
        mailServiceClient.send(request.toFeignFormat());
        log.info("Email enviado com sucesso para {}", request.getDestino());
    }

    @SuppressWarnings("unused")
    private void fallbackSendEmail(EmailRequest request, Throwable throwable) {
        log.error("Falha ao enviar email para {}. Será necessário reprocesso manual.", request.getDestino(), throwable);
    }
}
