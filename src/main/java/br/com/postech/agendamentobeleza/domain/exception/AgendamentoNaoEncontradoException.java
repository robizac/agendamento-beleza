package br.com.postech.agendamentobeleza.domain.exception;

/**
 * Exceção de runtime (não verificada) utilizada para indicar que um Agendamento
 * buscado por um identificador (ID) específico não foi encontrado no sistema.
 *
 * <p>Esta exceção deve ser lançada tipicamente pela camada de Serviço ou Repositório
 * e tratada pela camada de Controller para retornar uma resposta HTTP 404 Not Found.</p>
 */
public class AgendamentoNaoEncontradoException extends RuntimeException {

    /**
     * Construtor que recebe uma mensagem detalhada sobre o erro.
     *
     * @param message A mensagem de erro que descreve qual agendamento não foi encontrado.
     */
    public AgendamentoNaoEncontradoException(String message) {
        super(message);
    }
}
