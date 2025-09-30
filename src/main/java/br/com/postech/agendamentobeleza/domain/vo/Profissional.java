package br.com.postech.agendamentobeleza.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Representa a entidade de domínio Profissional, que é a raiz do agregado
 * e contém a lógica de negócio principal para o Profissional (ex: o método 'atualizar').
 * <p>
 * Usa Lombok para getters, construtores sem e com todos os argumentos.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Profissional {

    /**
     * Identificador único do Profissional (geralmente preenchido após a persistência).
     */
    private Long id;

    /**
     * Nome completo do profissional.
     */
    private String nome;

    /**
     * Referência ao estabelecimento onde o profissional trabalha.
     */
    private Estabelecimento estabelecimento;

    /**
     * Lista de serviços que este profissional pode realizar.
     */
    private List<Servico> servicos;

    /**
     * Construtor utilizado para a criação de um novo Profissional antes da persistência (sem ID).
     *
     * @param nome O nome do profissional.
     * @param estabelecimento O estabelecimento do profissional.
     * @param servicos A lista de serviços oferecidos.
     */
    public Profissional(String nome, Estabelecimento estabelecimento, List<Servico> servicos) {
        this.nome = nome;
        this.estabelecimento = estabelecimento;
        this.servicos = servicos;
    }

    /**
     * Lógica de domínio para atualizar os dados de um Profissional.
     * Este método garante que a atualização ocorra dentro da própria entidade,
     * mantendo a coesão e o encapsulamento.
     *
     * @param nome O novo nome do profissional.
     * @param estabelecimento O novo estabelecimento (se houver alteração de local).
     * @param servicos A nova lista de serviços oferecidos.
     * @return A própria instância de {@link Profissional} com os dados atualizados.
     */
    public Profissional atualizar(String nome, Estabelecimento estabelecimento, List<Servico> servicos) {
        this.nome = nome;
        this.estabelecimento = estabelecimento;
        this.servicos = servicos;
        return this;
    }
}
