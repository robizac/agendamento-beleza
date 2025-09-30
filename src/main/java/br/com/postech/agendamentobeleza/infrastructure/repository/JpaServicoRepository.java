package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.infrastructure.entity.ServicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório Spring Data JPA para a entidade {@link ServicoEntity}.
 * <p>
 * Estende {@link JpaRepository} para fornecer operações CRUD (Create, Read, Update, Delete)
 * e funcionalidades de paginação e ordenação para a tabela de 'servicos'.
 */
@Repository
public interface JpaServicoRepository extends JpaRepository<ServicoEntity, Long> {
    // Métodos de consulta customizados seriam adicionados aqui, se necessários.
}
