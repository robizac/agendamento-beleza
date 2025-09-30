package br.com.postech.agendamentobeleza.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

/**
 * Representa a entidade de persistência para Avaliações (Reviews), mapeada para a tabela 'avaliacoes' no banco de dados.
 *
 * <p>Esta classe faz parte da camada de Infraestrutura e serve para persistir
 * as notas e comentários dados por clientes a estabelecimentos.</p>
 */
@Entity
@Table(name = "avaliacoes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AvaliacaoEntity {

    /**
     * Identificador único da avaliação (Chave Primária).
     *
     * <p>Configurado para ser auto-gerado pelo banco de dados (estratégia IDENTITY).</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nota atribuída pelo cliente (e.g., de 1 a 5).
     */
    private Integer nota;

    /**
     * Comentário detalhado fornecido pelo cliente.
     */
    private String comentario;

    /**
     * ID de referência ao Cliente que realizou a avaliação.
     */
    private Long clienteId;

    /**
     * ID de referência ao Estabelecimento que está sendo avaliado.
     */
    private Long estabelecimentoId;

    /**
     * Verifica a igualdade entre objetos baseada unicamente no campo {@code id}.
     *
     * @param o O objeto a ser comparado.
     * @return {@code true} se os IDs forem iguais, {@code false} caso contrário.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AvaliacaoEntity that = (AvaliacaoEntity) o;
        return Objects.equals(id, that.id);
    }

    /**
     * Gera o código hash baseado unicamente no campo {@code id}, seguindo o contrato de {@code equals}.
     *
     * @return O valor do hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
