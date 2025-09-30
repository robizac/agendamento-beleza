package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.infrastructure.entity.EstabelecimentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface de Repositório de Acesso a Dados (DAO) para a entidade {@link EstabelecimentoEntity}.
 *
 * <p>Estende {@link JpaRepository}, fornecendo automaticamente métodos de CRUD (Create, Read, Update, Delete)
 * e funcionalidades de paginação e ordenação.</p>
 *
 * <ul>
 * <li>O tipo da entidade gerenciada é {@link EstabelecimentoEntity}.</li>
 * <li>O tipo da chave primária da entidade é {@code Long}.</li>
 * </ul>
 *
 * <p>Esta interface não precisa de implementação, pois o Spring Data JPA gera a implementação
 * em tempo de execução.</p>
 */
@Repository
public interface JpaEstabelecimentoRepository extends JpaRepository<EstabelecimentoEntity, Long> {
    // Métodos específicos de consulta (se necessários) seriam definidos aqui,
    // seguindo as convenções de nomes do Spring Data JPA.
}
