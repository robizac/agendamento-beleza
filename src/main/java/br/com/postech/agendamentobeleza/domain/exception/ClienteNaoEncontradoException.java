package br.com.postech.agendamentobeleza.domain.exception;

/**
 * Exceção de domínio customizada que deve ser lançada quando uma operação de busca
 * ou recuperação falha por não encontrar um cliente com o identificador ou critérios
 * especificados.
 * <p>
 * Esta exceção estende RuntimeException e é não verificada (unchecked),
 * simplificando o código que a lança.
 */
public class ClienteNaoEncontradoException extends RuntimeException {

    /**
     * Construtor que recebe a mensagem detalhada da exceção.
     *
     * @param message A mensagem que descreve a causa da exceção (e.g., "Cliente com ID X não encontrado").
     */
    public ClienteNaoEncontradoException(String message) {
        super(message);
    }
}
