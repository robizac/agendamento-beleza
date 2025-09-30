package br.com.postech.agendamentobeleza.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.Objects;

/**
 * Entidade JPA que representa um serviço oferecido pelo estabelecimento na tabela 'servicos'.
 * Esta entidade mapeia os dados do serviço e sua relação de N:1 com o estabelecimento.
 */
@Entity
@Table(name = "servicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServicoEntity {

    /**
     * Identificador único do serviço (Chave Primária).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome descritivo do serviço (ex: "Corte Masculino", "Manicure").
     */
    private String nome;

    /**
     * Descrição detalhada do serviço.
     */
    private String descricao;

    /**
     * Preço do serviço.
     */
    private Double preco;

    /**
     * Estabelecimento ao qual este serviço pertence.
     * Mapeamento Many-to-One (muitos serviços para um estabelecimento).
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estabelecimento_id")
    private EstabelecimentoEntity estabelecimento;

    /**
     * Implementação de {@code equals} baseada no ID para garantir unicidade em coleções.
     * @param o O objeto a ser comparado.
     * @return {@code true} se os objetos forem iguais, {@code false} caso contrário.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ServicoEntity servicoEntity = (ServicoEntity) o;
        return Objects.equals(id, servicoEntity.id);
    }

    /**
     * Implementação de {@code hashCode} baseada no ID.
     * @return O valor de hash.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
