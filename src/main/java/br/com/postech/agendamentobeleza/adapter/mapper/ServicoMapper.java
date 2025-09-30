package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.ServicoDTO;
import br.com.postech.agendamentobeleza.domain.vo.Servico;
import br.com.postech.agendamentobeleza.infrastructure.entity.ServicoEntity;

/**
 * Classe utilitária responsável por mapear objetos entre as camadas:
 * DTO (Adapter/API), Domain (VO) e Entity (Infrastructure/Database).
 */
public class ServicoMapper {

    /**
     * Construtor privado para impedir a instanciação desta classe utilitária.
     *
     * @throws UnsupportedOperationException Sempre lançada ao tentar instanciar.
     */
    private ServicoMapper() {
        throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
    }

    /**
     * Converte um objeto {@link ServicoEntity} (infraestrutura) para o objeto de domínio {@link Servico} (VO).
     *
     * @param entity A entidade de serviço do banco de dados.
     * @return O Value Object de Serviço, ou {@code null} se a entidade for {@code null}.
     */
    public static Servico toDomain(ServicoEntity entity) {
        if (entity == null) return null;
        return new Servico(
                entity.getId(),
                entity.getNome(),
                entity.getDescricao(),
                entity.getPreco(),
                entity.getEstabelecimento() != null ? entity.getEstabelecimento().getId() : null
        );
    }

    /**
     * Converte um objeto {@link ServicoDTO} (API/requisição) para o objeto de domínio {@link Servico} (VO).
     *
     * @param dto O DTO de serviço da requisição.
     * @return O Value Object de Serviço, ou {@code null} se o DTO for {@code null}.
     */
    public static Servico toDomain(ServicoDTO dto) {
        if (dto == null) return null;
        return new Servico(
                dto.id(),
                dto.nome(),
                dto.descricao(),
                dto.preco(),
                dto.estabelecimentoId()
        );
    }

    /**
     * Converte o objeto de domínio {@link Servico} (VO) para o DTO de resposta {@link ServicoDTO} (API).
     * O ID do estabelecimento é necessário para preencher o campo do DTO.
     *
     * @param domain O Value Object de Serviço.
     * @param estabelecimentoId O ID do estabelecimento ao qual o serviço pertence.
     * @return O DTO de Serviço, ou {@code null} se o objeto de domínio for {@code null}.
     */
    public static ServicoDTO toDTO(Servico domain, Long estabelecimentoId) {
        if (domain == null) return null;
        return new ServicoDTO(
                domain.getId(),
                domain.getNome(),
                domain.getDescricao(),
                domain.getPreco(),
                estabelecimentoId
        );
    }

    /**
     * Converte o objeto de domínio {@link Servico} (VO) para a entidade de banco de dados {@link ServicoEntity}.
     *
     * @param domain O Value Object de Serviço.
     * @return A Entidade de Serviço para persistência, ou {@code null} se o objeto de domínio for {@code null}.
     */
    public static ServicoEntity toEntity(Servico domain) {
        if (domain == null) return null;
        ServicoEntity entity = new ServicoEntity();
        entity.setId(domain.getId());
        entity.setNome(domain.getNome());
        entity.setDescricao(domain.getDescricao());
        entity.setPreco(domain.getPreco());
        // O relacionamento com EstabelecimentoEntity deve ser configurado na camada de serviço/infraestrutura.
        return entity;
    }
}
