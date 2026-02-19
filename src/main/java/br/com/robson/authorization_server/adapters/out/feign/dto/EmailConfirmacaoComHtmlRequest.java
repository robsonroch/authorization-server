package br.com.robson.authorization_server.adapters.out.feign.dto;

import java.util.List;
import java.util.Map;

import lombok.Data;

/**
 * DTO no formato esperado pelo mail-service.
 */
@Data
public class EmailConfirmacaoComHtmlRequest {

    private String destino;
    private String nomeUsuario;
    private String sistemaOrigem;
    private List<Map<String, Object>> conteudoHtml;
}
