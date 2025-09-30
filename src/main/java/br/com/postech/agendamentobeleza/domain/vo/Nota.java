package br.com.postech.agendamentobeleza.domain.vo;

/**
 * Record (Value Object) que representa uma nota de avaliação no sistema.
 *
 * <p>Este Record impõe uma regra de negócio fundamental: a nota deve estar
 * sempre dentro do intervalo inclusivo de 1 (mínimo) a 5 (máximo).</p>
 *
 * @param valor O valor inteiro da nota (rating), restrito entre 1 e 5.
 */
public record Nota(int valor) {
    /**
     * Construtor compacto para garantir a validade do valor da nota.
     *
     * @throws IllegalArgumentException se o valor da nota estiver fora do intervalo permitido (1 a 5).
     */
    public Nota {
        if (valor < 1 || valor > 5) {
            throw new IllegalArgumentException("Nota deve ser de 1 a 5");
        }
    }
}
