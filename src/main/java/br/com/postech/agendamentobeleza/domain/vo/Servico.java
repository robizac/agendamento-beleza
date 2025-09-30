package br.com.postech.agendamentobeleza.domain.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.Objects;

/**
 * Representa o Objeto de Domínio (Value Object) para um Serviço de Beleza.
 * <p>
 * Contém os atributos fundamentais e a lógica de negócio inerente a um serviço,
 * como a capacidade de atualização de seus próprios dados.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Servico {

    /**
     * Identificador único do serviço (chave primária).
     */
    private Long id;

    /**
     * Nome do serviço (ex: "Corte de Cabelo", "Manicure").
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
     * ID do estabelecimento ao qual este serviço pertence.
     */
    private Long estabelecimentoId;

    /**
     * Método de domínio para atualizar as informações mutáveis do serviço.
     * Este método reflete uma regra de negócio onde apenas o nome, descrição e preço
     * podem ser alterados após a criação do objeto.
     *
     * @param nome Novo nome do serviço.
     * @param descricao Nova descrição do serviço.
     * @param preco Novo preço do serviço.
     * @return A própria instância de {@link Servico} com os valores atualizados (fluent interface).
     */
    public Servico atualizar(String nome, String descricao, Double preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        return this;
    }

    /**
     * Define a igualdade com base apenas no ID, garantindo que dois objetos
     * de Serviço são considerados iguais se possuírem o mesmo identificador único.
     *
     * @param o O objeto a ser comparado.
     * @return true se os objetos forem iguais, false caso contrário.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Servico servico = (Servico) o;
        return Objects.equals(id, servico.id);
    }

    /**
     * Gera o hash code do objeto com base no ID.
     *
     * @return O valor de hash code do objeto.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
