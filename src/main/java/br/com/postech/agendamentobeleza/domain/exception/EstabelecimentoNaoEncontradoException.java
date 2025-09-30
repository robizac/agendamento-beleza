package br.com.postech.agendamentobeleza.domain.exception;

/**
 * Exceção de Domínio lançada quando uma tentativa de buscar um estabelecimento
 * por ID ou critérios específicos falha por não encontrar o registro correspondente.
 * Esta exceção estende {@link RuntimeException}, o que a torna uma exceção
 * não checada (unchecked), tipicamente usada em contextos de API REST
 * para ser capturada e mapeada para um status HTTP 404 Not Found.
 */
public class EstabelecimentoNaoEncontradoException extends RuntimeException {

    /**
     * Construtor que aceita uma mensagem detalhada sobre a causa da exceção.
     *
     * @param message A mensagem de erro que descreve o estabelecimento que não foi encontrado (ex: "Estabelecimento com ID X não encontrado.").
     */
    public EstabelecimentoNaoEncontradoException(String message) {
        super(message);
    }
}
