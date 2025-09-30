package br.com.postech.agendamentobeleza.domain.exception;

/**
 * Classe base para todas as exceções de negócio da aplicação.
 *
 * <p>Esta exceção representa uma falha causada pela violação de uma regra de negócio
 * ou por um estado inválido da aplicação, mas que é previsível e deve ser tratada
 * de forma específica, geralmente retornando um código de erro 4xx (Client Error)
 * na camada de API.</p>
 *
 * <p>Herda de {@code RuntimeException} (uncheked exception) para evitar a necessidade
 * de declarar 'throws' em todos os métodos que possam lançá-la, simplificando
 * a assinatura dos métodos da camada de serviço (use case).</p>
 */
public class NegocioException extends RuntimeException {

    /**
     * Construtor que recebe uma mensagem detalhando a causa da exceção.
     *
     * @param message A mensagem descritiva do erro de negócio ocorrido.
     */
    public NegocioException(String message) {
        super(message);
    }
}
