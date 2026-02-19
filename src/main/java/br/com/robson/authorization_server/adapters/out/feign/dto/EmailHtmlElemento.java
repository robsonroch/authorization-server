package br.com.robson.authorization_server.adapters.out.feign.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Elemento HTML do email.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailHtmlElemento {

    private String tag;
    private String conteudo;
}
