package br.com.postech.agendamentobeleza.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalTime;
import java.util.List;

/**
 * Entidade JPA que representa um Estabelecimento na camada de Infraestrutura,
 * correspondendo à tabela "estabelecimentos" no banco de dados.
 * <p>
 * Esta classe é utilizada para mapeamento e persistência de dados.
 */
@Entity
@Table(name = "estabelecimentos")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstabelecimentoEntity {

    /**
     * Identificador único do estabelecimento (Chave Primária).
     * Gerado automaticamente pelo banco de dados (Estratégia Identity).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome comercial do estabelecimento.
     */
    private String nome;
    /**
     * Rua/endereço do estabelecimento.
     */
    private String rua;
    /**
     * Cidade.
     */
    private String cidade;
    /**
     * Estado (UF).
     */
    private String estado;
    /**
     * Código de Endereçamento Postal (CEP).
     */
    private String cep;

    /**
     * Horário de abertura diário. Mapeado como {@link LocalTime}.
     */
    private LocalTime horarioAbertura;
    /**
     * Horário de fechamento diário. Mapeado como {@link LocalTime}.
     */
    private LocalTime horarioFechamento;

    /**
     * Lista de URLs ou identificadores das fotos do estabelecimento.
     * Mapeado como uma coleção de elementos (Tabela auxiliar, se configurado).
     */
    @ElementCollection
    private List<String> fotos;

    /**
     * Relação One-to-Many com {@link ServicoEntity}.
     * O campo {@code mappedBy = "estabelecimento"} indica que esta é a parte não proprietária
     * da relação, e {@code estabelecimento} é o campo na entidade {@code ServicoEntity}.
     * As operações de {@code persist} e {@code remove} são propagadas (CascadeType.ALL)
     * e os serviços órfãos são removidos (orphanRemoval = true).
     */
    @OneToMany(mappedBy = "estabelecimento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ServicoEntity> servicos;

    /**
     * Relação One-to-Many com {@link ProfissionalEntity}.
     * O campo {@code mappedBy = "estabelecimento"} indica que esta é a parte não proprietária
     * da relação.
     * As operações de {@code persist} e {@code remove} são propagadas (CascadeType.ALL)
     * e os profissionais órfãos são removidos (orphanRemoval = true).
     */
    @OneToMany(mappedBy = "estabelecimento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProfissionalEntity> profissionais;

    /**
     * Construtor auxiliar sem as listas de relacionamento, usado geralmente pelo Mapper
     * para conversão do objeto de domínio para a entidade de persistência.
     */
    public EstabelecimentoEntity(Long id, String nome, String rua, String cidade, String estado, String cep, LocalTime horarioAbertura, LocalTime horarioFechamento, List<String> fotos) {
        this.id = id;
        this.nome = nome;
        this.rua = rua;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.horarioAbertura = horarioAbertura;
        this.horarioFechamento = horarioFechamento;
        this.fotos = fotos;
    }
}
