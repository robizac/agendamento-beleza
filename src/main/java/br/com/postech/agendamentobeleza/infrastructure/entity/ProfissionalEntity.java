package br.com.postech.agendamentobeleza.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Representa a entidade de persistência (JPA Entity) para o conceito de Profissional.
 * <p>
 * Mapeia a tabela "profissionais" no banco de dados. Esta classe faz parte da
 * camada de infraestrutura, sendo responsável por toda a comunicação ORM (Object-Relational Mapping).
 * <p>
 * Utiliza Lombok para a geração automática de getters, setters e construtor sem argumentos.
 */
@Entity
@Table(name = "profissionais")
@Getter
@Setter
@NoArgsConstructor
public class ProfissionalEntity {

    /**
     * Identificador único do profissional.
     * É a chave primária da tabela, gerada automaticamente pelo banco de dados.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome do profissional.
     */
    private String nome;

    /**
     * Associação muitos-para-um (ManyToOne) com a entidade EstabelecimentoEntity.
     * Indica que muitos profissionais podem pertencer a um único estabelecimento.
     * O fetch type é LAZY para evitar o carregamento desnecessário do estabelecimento
     * em consultas de lista de profissionais.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estabelecimento_id")
    private EstabelecimentoEntity estabelecimento;

    /**
     * Associação muitos-para-muitos (ManyToMany) com a entidade ServicoEntity.
     * Representa a relação de que um profissional pode oferecer múltiplos serviços
     * e um serviço pode ser oferecido por múltiplos profissionais.
     * Mapeada pela tabela de junção 'profissional_servico'.
     */
    @ManyToMany
    @JoinTable(
            name = "profissional_servico",
            joinColumns = @JoinColumn(name = "profissional_id"),
            inverseJoinColumns = @JoinColumn(name = "servico_id"))
    private List<ServicoEntity> servicos;

    /**
     * Construtor completo utilizado para inicialização (geralmente em testes ou
     * em operações de conversão de DTO/VO para Entity).
     *
     * @param id O identificador do profissional.
     * @param nome O nome do profissional.
     * @param estabelecimento A entidade de estabelecimento associada.
     * @param servicos A lista de entidades de serviço que o profissional oferece.
     */
    public ProfissionalEntity(Long id, String nome, EstabelecimentoEntity estabelecimento, List<ServicoEntity> servicos) {
        this.id = id;
        this.nome = nome;
        this.estabelecimento = estabelecimento;
        this.servicos = servicos;
    }
}
