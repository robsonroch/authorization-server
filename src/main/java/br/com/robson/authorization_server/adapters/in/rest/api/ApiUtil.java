package br.com.robson.authorization_server.adapters.in.rest.api;

import java.io.IOException;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.context.request.NativeWebRequest;

/**
 * Utilitário mínimo para compatibilidade com interfaces geradas pelo OpenAPI.
 *
 * O gerador pode chamar este método para preencher exemplos de resposta.
 */
public final class ApiUtil {

    private ApiUtil() {
    }

    public static void setExampleResponse(NativeWebRequest request, String contentType, String example) {
        if (request == null) {
            return;
        }
        HttpServletResponse response = request.getNativeResponse(HttpServletResponse.class);
        if (response == null) {
            return;
        }
        response.setContentType(contentType);
        try {
            response.getWriter().write(example);
        } catch (IOException ex) {
            // Ignora erro de escrita do exemplo (apenas para stub em fase 2)
        }
    }
}
