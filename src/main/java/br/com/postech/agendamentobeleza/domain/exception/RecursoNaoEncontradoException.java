package br.com.postech.agendamentobeleza.domain.exception;

/**
 * Exceção de negócio para indicar que um recurso específico (entidade, registro,
 * documento) não pôde ser encontrado no sistema, geralmente através de um
 * identificador (ID) fornecido.
 *
 * <p>Exemplos de uso:
 * <ul>
 * <li>Cliente procurado por ID não existe.</li>
 * <li>Agendamento com um dado ID não foi encontrado.</li>
 * <li>Tentativa de atualização ou deleção de um registro inexistente.</li>
 * </ul>
 * </p>
 *
 * <p>Herda de {@link NegocioException}, o que permite que a camada de API/Controller
 * trate esta exceção de forma padronizada, mapeando-a tipicamente para um
 * status HTTP 404 (Not Found).</p>
 */
public class RecursoNaoEncontradoException extends NegocioException {

    /**
     * Construtor que recebe uma mensagem detalhando o recurso que não foi encontrado.
     *
     * @param message A mensagem descritiva do recurso ausente.
     */
    public RecursoNaoEncontradoException(String message) {
        super(message);
    }
}
