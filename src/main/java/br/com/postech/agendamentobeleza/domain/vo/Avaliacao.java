package br.com.postech.agendamentobeleza.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

/**
 * Objeto de Valor (VO) que representa uma Avaliação ou 'Review' de um cliente
 * para um estabelecimento.
 * <p>
 * Este objeto encapsula os dados essenciais de uma avaliação, incluindo nota,
 * comentário e os IDs de referência do cliente e do estabelecimento.
 * </p>
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Avaliacao {

    /**
     * Identificador único da avaliação.
     */
    private Long id;
    /**
     * Nota atribuída pelo cliente (e.g., de 1 a 5).
     */
    private Integer nota;
    /**
     * Comentário opcional fornecido pelo cliente.
     */
    private String comentario;
    /**
     * ID do cliente que realizou a avaliação.
     */
    private Long clienteId;
    /**
     * ID do estabelecimento que recebeu a avaliação.
     */
    private Long estabelecimentoId;

    /**
     * Atualiza o objeto de domínio atual com os dados não nulos ou não vazios
     * de um novo objeto de avaliação.
     * <p>
     * Este método é tipicamente usado para aplicar atualizações parciais (PATCH)
     * garantindo que apenas os campos {@code nota} e {@code comentario}
     * fornecidos na {@code novaAvaliacao} sejam alterados.
     * </p>
     *
     * @param novaAvaliacao O objeto {@link Avaliacao} contendo os novos dados a serem aplicados.
     * @return A própria instância atualizada (fluente).
     */
    public Avaliacao atualizarAvaliacao(Avaliacao novaAvaliacao) {
        if (novaAvaliacao.getNota() != null) {
            this.nota = novaAvaliacao.getNota();
        }
        if (novaAvaliacao.getComentario() != null && !novaAvaliacao.getComentario().isBlank()) {
            this.comentario = novaAvaliacao.getComentario();
        }
        return this;
    }

    /**
     * Compara este objeto com outro. Duas avaliações são consideradas iguais
     * se e somente se tiverem o mesmo {@code id}.
     *
     * @param o O objeto a ser comparado.
     * @return {@code true} se os IDs forem iguais, {@code false} caso contrário.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Avaliacao avaliacao = (Avaliacao) o;
        return Objects.equals(id, avaliacao.id);
    }

    /**
     * Gera um código hash baseado apenas no {@code id} da avaliação,
     * seguindo o contrato de {@code equals}.
     *
     * @return O código hash do objeto.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
