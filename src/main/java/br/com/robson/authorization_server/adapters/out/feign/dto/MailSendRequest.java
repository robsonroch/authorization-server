package br.com.robson.authorization_server.adapters.out.feign.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Payload para envio de email.
 */
@Data
@AllArgsConstructor
public class MailSendRequest {

    private String to;
    private String subject;
    private String body;
}
