package br.com.robson.authorization_server.adapters.out.feign.dto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import lombok.Builder;
import lombok.Data;

/**
 * Request interno para envio de email.
 */
@Data
@Builder
public class EmailRequest {

    private String destino;
    private String nomeUsuario;
    private String sistemaOrigem;
    private List<EmailHtmlElemento> conteudoHtml;

    public EmailConfirmacaoComHtmlRequest toFeignFormat() {
        List<Map<String, Object>> html = conteudoHtml.stream()
            .map(elemento -> {
                Map<String, Object> map = new HashMap<>();
                map.put("tag", elemento.getTag());
                map.put("conteudo", elemento.getConteudo());
                return map;
            })
                .collect(Collectors.toList());

        EmailConfirmacaoComHtmlRequest request = new EmailConfirmacaoComHtmlRequest();
        request.setDestino(destino);
        request.setNomeUsuario(nomeUsuario);
        request.setSistemaOrigem(sistemaOrigem);
        request.setConteudoHtml(html);
        return request;
    }
}
