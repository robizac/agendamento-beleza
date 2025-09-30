package br.com.postech.agendamentobeleza.adapter.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

/**
 * Record para padronizar o corpo da resposta de erro da API.
 * Este objeto é usado para fornecer detalhes consistentes e informativos
 * sobre exceções e erros que ocorrem durante o processamento de requisições.
 *
 * @param timestamp O momento em que o erro ocorreu, em formato ISO-8601.
 * @param status O código de status HTTP do erro (ex: 404, 500).
 * @param error O nome ou tipo do erro (ex: Not Found, Internal Server Error).
 * @param message Uma mensagem descritiva do erro, útil para o desenvolvedor.
 * @param path O URI da requisição que gerou o erro.
 */
@Schema(description = "Estrutura padronizada para detalhes de erro da API.")
public record DetalhesDoErro(
        @Schema(description = "Timestamp em que o erro ocorreu (ISO-8601).", example = "2023-10-27T12:34:56.789Z")
        String timestamp,

        @Schema(description = "Código de status HTTP da resposta.", example = "404")
        Integer status,

        @Schema(description = "Nome do erro ou classe de exceção.", example = "Not Found")
        String error,

        @Schema(description = "Mensagem descritiva do erro.", example = "Recurso não encontrado para o ID fornecido.")
        String message,

        @Schema(description = "Caminho (URI) da requisição que causou o erro.", example = "/servicos/99")
        String path
) {
    /**
     * Constrói uma nova instância de DetalhesDoErro, definindo o timestamp
     * automaticamente com o momento atual.
     *
     * @param status O código de status HTTP do erro.
     * @param error O tipo de erro (ex: 'Bad Request').
     * @param message A mensagem detalhada do erro.
     * @param path O caminho da requisição.
     * @return Uma instância preenchida de DetalhesDoErro.
     */
    public static DetalhesDoErro from(Integer status, String error, String message, String path) {
        return new DetalhesDoErro(Instant.now().toString(), status, error, message, path);
    }
}
