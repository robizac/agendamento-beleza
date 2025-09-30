package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.infrastructure.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório específico da Infraestrutura (Adaptador de Saída).
 * <p>
 * Esta interface estende {@code JpaRepository}, delegando ao Spring Data JPA
 * a responsabilidade de gerar a implementação concreta para operações CRUD
 * na Entidade {@code ClienteEntity}.
 * <p>
 * Ela é usada exclusivamente pela implementação do Adaptador {@code ClienteRepositoryImpl},
 * isolando o Domínio dos detalhes da tecnologia JPA.
 */
@Repository
public interface JpaClienteRepository extends JpaRepository<ClienteEntity, Long> {
}
