package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.AgendamentoDTO;
import br.com.postech.agendamentobeleza.domain.vo.Agendamento;
import br.com.postech.agendamentobeleza.infrastructure.entity.AgendamentoEntity;

/**
 * Classe utilitária responsável por realizar o mapeamento (conversão)
 * entre os objetos de transporte de dados (DTO), a entidade do banco de dados (Entity)
 * e o objeto de valor de domínio (VO/Domain).
 *
 * <p>Contém métodos estáticos para conversão, garantindo a separação de responsabilidades
 * entre as camadas.</p>
 */
public class AgendamentoMapper {

    /**
     * Construtor privado para evitar a instanciação da classe utilitária.
     * @throws UnsupportedOperationException sempre que for tentada a instanciação.
     */
    private AgendamentoMapper() {
        throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
    }

    /**
     * Converte um objeto {@link AgendamentoEntity} em um objeto de domínio {@link Agendamento}.
     *
     * @param entity A entidade JPA a ser convertida.
     * @return O objeto de domínio Agendamento, ou {@code null} se a entidade for nula.
     */
    public static Agendamento toDomain(AgendamentoEntity entity) {
        if (entity == null) return null;
        return new Agendamento(
                entity.getId(),
                entity.getDataHora(),
                entity.getStatus(),
                entity.getServicoId(),
                entity.getProfissionalId(),
                entity.getClienteId()
        );
    }

    /**
     * Converte um objeto {@link AgendamentoDTO} em um objeto de domínio {@link Agendamento}.
     *
     * @param dto O DTO de Agendamento (usado geralmente na entrada de dados via Controller).
     * @return O objeto de domínio Agendamento, ou {@code null} se o DTO for nulo.
     */
    public static Agendamento toDomain(AgendamentoDTO dto) {
        if (dto == null) return null;
        return new Agendamento(
                dto.id(),
                dto.dataHora(),
                dto.status(),
                dto.servicoId(),
                dto.profissionalId(),
                dto.clienteId()
        );
    }

    /**
     * Converte um objeto de domínio {@link Agendamento} em um {@link AgendamentoDTO}.
     *
     * @param domain O objeto de domínio Agendamento.
     * @return O DTO de Agendamento (usado geralmente na saída de dados via Controller), ou {@code null} se o domínio for nulo.
     */
    public static AgendamentoDTO toDTO(Agendamento domain) {
        if (domain == null) return null;
        return new AgendamentoDTO(
                domain.getId(),
                domain.getDataHora(),
                domain.getStatus(),
                domain.getServicoId(),
                domain.getProfissionalId(),
                domain.getClienteId()
        );
    }

    /**
     * Converte um objeto de domínio {@link Agendamento} em um {@link AgendamentoEntity}.
     *
     * @param domain O objeto de domínio Agendamento.
     * @return A entidade JPA de Agendamento (usada para persistência no banco de dados), ou {@code null} se o domínio for nulo.
     */
    public static AgendamentoEntity toEntity(Agendamento domain) {
        if (domain == null) return null;
        return new AgendamentoEntity(
                domain.getId(),
                domain.getDataHora(),
                domain.getStatus(),
                domain.getServicoId(),
                domain.getProfissionalId(),
                domain.getClienteId()
        );
    }
}
