package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.AvaliacaoDTO;
import br.com.postech.agendamentobeleza.domain.vo.Avaliacao;
import br.com.postech.agendamentobeleza.infrastructure.entity.AvaliacaoEntity;

/**
 * Classe utilitária responsável por realizar o mapeamento entre os diferentes modelos de dados
 * (DTO, Domain/VO e Entity) da Avaliação.
 * <p>
 * Garante a conversão de objetos para a camada correta da arquitetura (Controller, Service/Core, Infraestrutura).
 * </p>
 */
public class AvaliacaoMapper {

    /**
     * Construtor privado para evitar a instanciação da classe utilitária.
     * @throws UnsupportedOperationException Se for tentada a instanciação.
     */
    private AvaliacaoMapper() {
        throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
    }

    /**
     * Converte um {@link AvaliacaoDTO} (Modelo de API) para um {@link Avaliacao} (Modelo de Domínio/VO).
     *
     * @param dto O DTO de entrada.
     * @return O objeto de domínio {@link Avaliacao}, ou null se o DTO for null.
     */
    public static Avaliacao toDomain(AvaliacaoDTO dto) {
        if (dto == null) return null;
        return new Avaliacao(
                dto.id(),
                dto.nota(),
                dto.comentario(),
                dto.clienteId(),
                dto.estabelecimentoId()
        );
    }

    /**
     * Converte um {@link Avaliacao} (Modelo de Domínio/VO) para um {@link AvaliacaoDTO} (Modelo de API).
     *
     * @param domain O objeto de domínio de entrada.
     * @return O DTO {@link AvaliacaoDTO}, ou null se o objeto de domínio for null.
     */
    public static AvaliacaoDTO toDTO(Avaliacao domain) {
        if (domain == null) return null;
        return new AvaliacaoDTO(
                domain.getId(),
                domain.getNota(),
                domain.getComentario(),
                domain.getClienteId(),
                domain.getEstabelecimentoId()
        );
    }

    /**
     * Converte um {@link AvaliacaoEntity} (Modelo de Infraestrutura) para um {@link Avaliacao} (Modelo de Domínio/VO).
     *
     * @param entity A entidade de infraestrutura de entrada (usado na leitura do banco de dados).
     * @return O objeto de domínio {@link Avaliacao}, ou null se a Entity for null.
     */
    public static Avaliacao toDomain(AvaliacaoEntity entity) {
        if (entity == null) return null;
        return new Avaliacao(
                entity.getId(),
                entity.getNota(),
                entity.getComentario(),
                entity.getClienteId(),
                entity.getEstabelecimentoId()
        );
    }

    /**
     * Converte um {@link Avaliacao} (Modelo de Domínio/VO) para um {@link AvaliacaoEntity} (Modelo de Infraestrutura).
     *
     * @param domain O objeto de domínio de entrada (usado na escrita para o banco de dados).
     * @return A entidade {@link AvaliacaoEntity}, ou null se o objeto de domínio for null.
     */
    public static AvaliacaoEntity toEntity(Avaliacao domain) {
        if (domain == null) return null;
        return new AvaliacaoEntity(
                domain.getId(),
                domain.getNota(),
                domain.getComentario(),
                domain.getClienteId(),
                domain.getEstabelecimentoId()
        );
    }
}
