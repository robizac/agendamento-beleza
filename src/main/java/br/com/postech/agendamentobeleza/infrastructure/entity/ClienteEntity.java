package br.com.postech.agendamentobeleza.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidade de Mapeamento JPA para a tabela 'clientes' no banco de dados.
 * <p>
 * Esta classe atua como um Adaptador da camada de Infraestrutura, responsável por
 * persistir o estado do objeto de domínio {@code Cliente} usando a tecnologia JPA/Hibernate.
 * <p>
 * O domínio (VO Cliente) é convertido para esta Entity antes de ser salvo e vice-versa,
 * isolando o domínio dos detalhes de persistência.
 */
@Entity
@Table(name = "clientes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteEntity {

    /**
     * Identificador único da entidade e chave primária na tabela 'clientes'.
     * Gerado automaticamente pelo banco de dados (estratégia IDENTITY).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome do cliente.
     */
    private String nome;

    /**
     * Endereço de e-mail do cliente.
     */
    private String email;

    /**
     * Número de telefone do cliente (armazenado como String simples na base de dados).
     */
    private String telefone;
}
