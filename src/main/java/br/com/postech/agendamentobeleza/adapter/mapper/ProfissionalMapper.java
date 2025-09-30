package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.ProfissionalDTO;
import br.com.postech.agendamentobeleza.domain.vo.Profissional;
import br.com.postech.agendamentobeleza.infrastructure.entity.ProfissionalEntity;

import java.util.stream.Collectors;

/**
 * Classe utilitária responsável por mapear objetos de Profissional entre as camadas
 * da aplicação: DTO (Transferência), Domain/VO (Regra de Negócio) e Entity (Infraestrutura/Banco de Dados).
 * Garante a segregação de responsabilidades e a aderência à Clean Architecture.
 */
public class ProfissionalMapper {

    private ProfissionalMapper() {
        // Impede a instanciação da classe utilitária
        throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
    }

    /**
     * Converte um objeto {@link ProfissionalEntity} (Infraestrutura) para um objeto {@link Profissional} (Domínio/VO).
     *
     * @param entity A entidade de banco de dados do profissional.
     * @return O Value Object (VO) de Profissional, ou null se a entidade for null.
     */
    public static Profissional toDomain(ProfissionalEntity entity) {
        if (entity == null) return null;
        return new Profissional(
                entity.getId(),
                entity.getNome(),
                EstabelecimentoMapper.toDomain(entity.getEstabelecimento()),
                entity.getServicos() != null ? entity.getServicos().stream()
                        .map(ServicoMapper::toDomain)
                        .collect(Collectors.toList()) : null
        );
    }

    /**
     * Converte um objeto {@link ProfissionalDTO} (Transferência) para um objeto {@link Profissional} (Domínio/VO).
     *
     * @param dto O Data Transfer Object (DTO) do profissional recebido ou enviado pelo Controller.
     * @return O Value Object (VO) de Profissional, ou null se o DTO for null.
     */
    public static Profissional toDomain(ProfissionalDTO dto) {
        if (dto == null) return null;
        return new Profissional(
                dto.id(),
                dto.nome(),
                EstabelecimentoMapper.toDomain(dto.estabelecimento()),
                dto.servicos() != null ? dto.servicos().stream()
                        .map(ServicoMapper::toDomain)
                        .collect(Collectors.toList()) : null
        );
    }

    /**
     * Converte um objeto {@link Profissional} (Domínio/VO) para um objeto {@link ProfissionalDTO} (Transferência).
     *
     * @param domain O Value Object (VO) de Profissional.
     * @return O Data Transfer Object (DTO) pronto para ser exposto pelo Controller, ou null se o VO for null.
     */
    public static ProfissionalDTO toDTO(Profissional domain) {
        if (domain == null) return null;
        return new ProfissionalDTO(
                domain.getId(),
                domain.getNome(),
                EstabelecimentoMapper.toDTO(domain.getEstabelecimento()),
                domain.getServicos() != null ? domain.getServicos().stream()
                        // Nota: O mapeamento de Servico para DTO aqui exige o ID do estabelecimento
                        .map(servico -> ServicoMapper.toDTO(servico, domain.getEstabelecimento().getId()))
                        .collect(Collectors.toList()) : null
        );
    }

    /**
     * Converte um objeto {@link Profissional} (Domínio/VO) para um objeto {@link ProfissionalEntity} (Infraestrutura).
     *
     * @param domain O Value Object (VO) de Profissional.
     * @return A Entidade de Profissional pronta para ser persistida no banco de dados, ou null se o VO for null.
     */
    public static ProfissionalEntity toEntity(Profissional domain) {
        if (domain == null) return null;
        return new ProfissionalEntity(
                domain.getId(),
                domain.getNome(),
                EstabelecimentoMapper.toEntity(domain.getEstabelecimento()),
                domain.getServicos() != null ? domain.getServicos().stream()
                        .map(ServicoMapper::toEntity)
                        .collect(Collectors.toList()) : null
        );
    }
}
