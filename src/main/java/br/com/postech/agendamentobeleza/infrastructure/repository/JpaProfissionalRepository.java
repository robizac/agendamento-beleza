package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.infrastructure.entity.ProfissionalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface de repositório para acesso a dados da entidade {@link ProfissionalEntity}.
 * <p>
 * Esta interface estende {@link JpaRepository}, fornecendo automaticamente
 * métodos CRUD (Create, Read, Update, Delete) e funcionalidades de paginação e ordenação
 * para a entidade {@link ProfissionalEntity}, utilizando {@code Long} como tipo da chave primária.
 * <p>
 * É anotada com {@code @Repository} para ser reconhecida pelo Spring como um componente
 * da camada de persistência.
 */
@Repository
public interface JpaProfissionalRepository extends JpaRepository<ProfissionalEntity, Long> {
    // Métodos personalizados de consulta podem ser definidos aqui, seguindo
    // as convenções de nomeação do Spring Data JPA (ex: findByNome)
}
