package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.infrastructure.entity.AvaliacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Interface de Repositório do Spring Data JPA para a entidade {@link AvaliacaoEntity}.
 *
 * <p>Fornece métodos CRUD básicos e consultas customizadas para a persistência de avaliações.</p>
 */
@Repository
public interface JpaAvaliacaoRepository extends JpaRepository<AvaliacaoEntity, Long> {

    /**
     * Busca e retorna uma lista de todas as {@code AvaliacaoEntity} associadas a um
     * determinado ID de estabelecimento.
     *
     * <p>O Spring Data JPA gera automaticamente a query SQL correspondente a partir do nome do método.</p>
     *
     * @param estabelecimentoId O ID do estabelecimento para o qual as avaliações devem ser buscadas.
     * @return Uma lista de entidades de avaliação.
     */
    List<AvaliacaoEntity> findByEstabelecimentoId(Long estabelecimentoId);
}
