package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.EstabelecimentoDTO;
import br.com.postech.agendamentobeleza.domain.vo.Estabelecimento;
import br.com.postech.agendamentobeleza.domain.vo.HorarioFuncionamento;
import br.com.postech.agendamentobeleza.infrastructure.entity.EstabelecimentoEntity;

/**
 * Classe utilitária responsável por converter objetos entre as camadas (DTO, Domain VO e Entity).
 * Garante a conversão correta dos dados, incluindo a criação do Value Object {@link HorarioFuncionamento}.
 */
public class EstabelecimentoMapper {

    /**
     * Construtor privado para evitar a instanciação desta classe utilitária.
     *
     * @throws UnsupportedOperationException sempre que for tentada a instanciação.
     */
    private EstabelecimentoMapper() {
        throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
    }

    /**
     * Converte um objeto de Entidade (camada de infraestrutura) para o Value Object de Domínio.
     *
     * @param entity O objeto {@link EstabelecimentoEntity} a ser convertido.
     * @return O objeto {@link Estabelecimento} de Domínio correspondente, ou {@code null} se a entrada for {@code null}.
     */
    public static Estabelecimento toDomain(EstabelecimentoEntity entity) {
        if (entity == null) return null;
        return new Estabelecimento(
                entity.getId(),
                entity.getNome(),
                entity.getRua(),
                entity.getCidade(),
                entity.getEstado(),
                entity.getCep(),
                new HorarioFuncionamento(entity.getHorarioAbertura()),
                new HorarioFuncionamento(entity.getHorarioFechamento()),
                entity.getFotos()
        );
    }

    /**
     * Converte um objeto DTO (camada de adaptação/API) para o Value Object de Domínio.
     *
     * @param dto O objeto {@link EstabelecimentoDTO} a ser convertido.
     * @return O objeto {@link Estabelecimento} de Domínio correspondente, ou {@code null} se a entrada for {@code null}.
     */
    public static Estabelecimento toDomain(EstabelecimentoDTO dto) {
        if (dto == null) return null;
        return new Estabelecimento(
                dto.id(),
                dto.nome(),
                dto.rua(),
                dto.cidade(),
                dto.estado(),
                dto.cep(),
                new HorarioFuncionamento(dto.horarioAbertura()),
                new HorarioFuncionamento(dto.horarioFechamento()),
                dto.fotos()
        );
    }

    /**
     * Converte um Value Object de Domínio para um DTO (camada de adaptação/API).
     *
     * @param domain O objeto {@link Estabelecimento} de Domínio a ser convertido.
     * @return O objeto {@link EstabelecimentoDTO} correspondente, ou {@code null} se a entrada for {@code null}.
     */
    public static EstabelecimentoDTO toDTO(Estabelecimento domain) {
        if (domain == null) return null;
        return new EstabelecimentoDTO(
                domain.getId(),
                domain.getNome(),
                domain.getRua(),
                domain.getCidade(),
                domain.getEstado(),
                domain.getCep(),
                domain.getHorarioAbertura().horario(),
                domain.getHorarioFechamento().horario(),
                domain.getFotos()
        );
    }

    /**
     * Converte um Value Object de Domínio para uma Entidade (camada de infraestrutura).
     *
     * @param domain O objeto {@link Estabelecimento} de Domínio a ser convertido.
     * @return O objeto {@link EstabelecimentoEntity} correspondente, ou {@code null} se a entrada for {@code null}.
     */
    public static EstabelecimentoEntity toEntity(Estabelecimento domain) {
        if (domain == null) return null;
        return new EstabelecimentoEntity(
                domain.getId(),
                domain.getNome(),
                domain.getRua(),
                domain.getCidade(),
                domain.getEstado(),
                domain.getCep(),
                domain.getHorarioAbertura().horario(),
                domain.getHorarioFechamento().horario(),
                domain.getFotos()
        );
    }
}
