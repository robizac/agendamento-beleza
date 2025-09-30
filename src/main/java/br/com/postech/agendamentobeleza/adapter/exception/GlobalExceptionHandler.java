package br.com.postech.agendamentobeleza.adapter.exception;

import br.com.postech.agendamentobeleza.domain.exception.NegocioException;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

/**
 * Classe de tratamento de exceções globais para a API.
 * Utiliza {@code @ControllerAdvice} para interceptar e processar
 * exceções lançadas por todos os controladores REST, garantindo
 * respostas HTTP padronizadas e informativas.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Manipula exceções de {@link RecursoNaoEncontradoException}.
     * Retorna o status HTTP **404 Not Found** com o corpo padronizado {@link DetalhesDoErro}.
     *
     * @param ex A exceção de Recurso Não Encontrado.
     * @param request O contexto da requisição web.
     * @return Uma {@code ResponseEntity} com o detalhe do erro e status 404.
     */
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<DetalhesDoErro> handleRecursoNaoEncontradoException(RecursoNaoEncontradoException ex, WebRequest request) {
        DetalhesDoErro errorDetails = DetalhesDoErro.from(
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                ex.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    /**
     * Manipula exceções de regras de negócio ({@link NegocioException}).
     * Estas exceções geralmente indicam um problema com os dados fornecidos pelo cliente.
     * Retorna o status HTTP **400 Bad Request** com o corpo padronizado {@link DetalhesDoErro}.
     *
     * @param ex A exceção de Negócio.
     * @param request O contexto da requisição web.
     * @return Uma {@code ResponseEntity} com o detalhe do erro e status 400.
     */
    @ExceptionHandler(NegocioException.class)
    public ResponseEntity<DetalhesDoErro> handleNegocioException(NegocioException ex, WebRequest request) {
        DetalhesDoErro errorDetails = DetalhesDoErro.from(
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                ex.getMessage(),
                request.getDescription(false).replace("uri=", "")
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    /**
     * Manipula exceções de validação do corpo da requisição (JSON/DTO)
     * geradas pelas anotações Jakarta Validation (ex: @NotBlank, @NotNull).
     * Retorna o status HTTP **400 Bad Request** com um {@code Map} contendo
     * os campos inválidos e suas respectivas mensagens de erro.
     *
     * @param ex A exceção de Argumento de Método Não Válido.
     * @return Uma {@code ResponseEntity} contendo o mapa de erros de validação e status 400.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    /**
     * Manipula exceções de tipo de argumento inválido em parâmetros da URL (Path Variables ou Query Params),
     * quando o valor não pode ser convertido para o tipo esperado.
     * Retorna o status HTTP **400 Bad Request** com o corpo padronizado {@link DetalhesDoErro}.
     *
     * @param ex A exceção de Tipo de Argumento Inválido.
     * @param request O contexto da requisição web.
     * @return Uma {@code ResponseEntity} com o detalhe do erro e status 400.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<DetalhesDoErro> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex, WebRequest request) {
        String mensagem = String.format("O parâmetro '%s' com valor '%s' não pôde ser convertido para o tipo esperado '%s'.",
                ex.getName(), ex.getValue(), ex.getRequiredType().getSimpleName());

        DetalhesDoErro errorDetails = DetalhesDoErro.from(
                HttpStatus.BAD_REQUEST.value(),
                "Tipo de Argumento Inválido",
                mensagem,
                request.getDescription(false).replace("uri=", "")
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }
}
