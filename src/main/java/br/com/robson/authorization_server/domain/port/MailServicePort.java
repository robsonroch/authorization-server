package br.com.robson.authorization_server.domain.port;

import br.com.robson.authorization_server.adapters.out.feign.dto.EmailRequest;

/**
 * Porta para envio de emails.
 */
public interface MailServicePort {

    void sendEmail(EmailRequest request);
}
