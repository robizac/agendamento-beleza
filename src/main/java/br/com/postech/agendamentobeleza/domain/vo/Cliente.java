package br.com.postech.agendamentobeleza.domain.vo;

import lombok.Getter;
import lombok.AllArgsConstructor;

/**
 * Representa a Entidade de Domínio Cliente.
 * <p>
 * Esta classe é o objeto central do domínio. Embora contenha um ID (comportamento típico de uma Entidade),
 * ela também incorpora as regras de negócio relacionadas a si mesma.
 * <p>
 * Nota: O uso de Lombok (@Getter, @AllArgsConstructor) simplifica a criação de getters e construtores,
 * mas o comportamento (método 'atualizar') é definido explicitamente aqui.
 */
@Getter
@AllArgsConstructor
public class Cliente {

    /**
     * Identificador único do Cliente. Pode ser nulo até ser persistido pela primeira vez.
     */
    private Long id;

    /**
     * Nome completo do cliente.
     */
    private String nome;

    /**
     * Endereço de e-mail do cliente, usado para comunicação e login.
     */
    private String email;

    /**
     * Objeto de Valor (VO) Telefone, garantindo que o número siga um formato válido e unificado.
     */
    private Telefone telefone;

    /**
     * Atualiza as informações do cliente.
     * <p>
     * Este método implementa uma regra de negócio que assegura a imutabilidade do objeto de valor.
     * Em vez de modificar o estado interno do objeto atual (mutabilidade), um *novo* objeto Cliente
     * é criado com os dados atualizados, mantendo o mesmo ID. Isso é importante para sistemas que
     * valorizam o registro de histórico e a rastreabilidade (event sourcing).
     *
     * @param nome O novo nome do cliente.
     * @param email O novo email do cliente.
     * @param telefone O novo objeto de valor Telefone.
     * @return Uma *nova* instância de Cliente com os dados atualizados.
     */
    public Cliente atualizar(String nome, String email, Telefone telefone) {
        // Cria uma nova instância com o mesmo ID (imutabilidade) e os novos dados
        return new Cliente(this.id, nome, email, telefone);
    }
}
