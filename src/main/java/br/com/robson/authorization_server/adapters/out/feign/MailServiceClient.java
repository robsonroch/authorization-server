package br.com.robson.authorization_server.adapters.out.feign;

import br.com.robson.authorization_server.adapters.out.feign.dto.EmailConfirmacaoComHtmlRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Cliente Feign para o mail-service.
 */
@FeignClient(name = "emailClient", url = "${email-service.client.url}")
public interface MailServiceClient {

    @PostMapping("/emails/confirmacao-html")
    ResponseEntity<Void> send(@RequestBody EmailConfirmacaoComHtmlRequest request);
}
