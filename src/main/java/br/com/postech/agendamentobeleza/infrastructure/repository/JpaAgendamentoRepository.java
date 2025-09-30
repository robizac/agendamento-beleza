package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.infrastructure.entity.AgendamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface de repositório da camada de Infraestrutura para a entidade {@link AgendamentoEntity}.
 *
 * <p>Esta interface estende {@link JpaRepository}, fornecendo métodos CRUD (Create, Read, Update, Delete)
 * e funcionalidades de paginação e ordenação prontos para uso, conforme o padrão Spring Data JPA.</p>
 *
 * <ul>
 * <li>O primeiro parâmetro (&lt;AgendamentoEntity&gt;) indica a entidade que será gerenciada.</li>
 * <li>O segundo parâmetro (&lt;Long&gt;) indica o tipo da chave primária da entidade.</li>
 * </ul>
 *
 * <p>Esta interface não necessita de implementação, pois o Spring Data JPA gera o código
 * em tempo de execução com base no mapeamento da entidade.</p>
 */
@Repository
public interface JpaAgendamentoRepository extends JpaRepository<AgendamentoEntity, Long> {
    // Métodos personalizados de consulta, como 'findByProfissionalId' ou 'findByStatus',
    // poderiam ser adicionados aqui se necessário, mas para o CRUD básico esta interface já está completa.
}
