package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.AgendamentoDTO;
import br.com.postech.agendamentobeleza.domain.vo.Agendamento;
import br.com.postech.agendamentobeleza.domain.vo.StatusAgendamento;
import br.com.postech.agendamentobeleza.infrastructure.entity.AgendamentoEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes unitários para {@link AgendamentoMapper}.
 *
 * <p>Responsável por verificar se os mapeamentos entre
 * {@link AgendamentoDTO}, {@link Agendamento} (Domínio) e {@link AgendamentoEntity} (Infraestrutura)
 * estão sendo realizados corretamente em todas as direções.</p>
 */
@DisplayName("Testes para a classe AgendamentoMapper")
class AgendamentoMapperTest {

    private AgendamentoDTO agendamentoDTO;
    private Agendamento agendamentoDomain;
    private AgendamentoEntity agendamentoEntity;

    /**
     * Inicializa os objetos de teste (DTO, Domínio, Entidade) antes de cada método de teste.
     */
    @BeforeEach
    void setUp() {
        LocalDateTime now = LocalDateTime.now();
        this.agendamentoDTO = new AgendamentoDTO(
                1L, now, StatusAgendamento.PENDENTE, 1L, 1L, 1L
        );
        this.agendamentoDomain = new Agendamento(
                1L, now, StatusAgendamento.PENDENTE, 1L, 1L, 1L
        );
        this.agendamentoEntity = new AgendamentoEntity(
                1L, now, StatusAgendamento.PENDENTE, 1L, 1L, 1L
        );
    }

    /**
     * Testa o mapeamento de {@link AgendamentoDTO} para {@link Agendamento} (Domínio).
     * Garante que todos os campos do DTO são transferidos corretamente para o objeto de Domínio.
     */
    @Test
    @DisplayName("Deve mapear de DTO para Domínio")
    void deveMapearDeDtoParaDominio() {
        Agendamento domain = AgendamentoMapper.toDomain(agendamentoDTO);
        assertNotNull(domain);
        assertEquals(agendamentoDTO.id(), domain.getId());
        assertEquals(agendamentoDTO.dataHora(), domain.getDataHora());
        assertEquals(agendamentoDTO.status(), domain.getStatus());
        assertEquals(agendamentoDTO.servicoId(), domain.getServicoId());
        assertEquals(agendamentoDTO.profissionalId(), domain.getProfissionalId());
        assertEquals(agendamentoDTO.clienteId(), domain.getClienteId());
    }

    /**
     * Testa o mapeamento de {@link Agendamento} (Domínio) para {@link AgendamentoDTO}.
     * Garante que todos os campos do Domínio são transferidos corretamente para o DTO.
     */
    @Test
    @DisplayName("Deve mapear de Domínio para DTO")
    void deveMapearDeDominioParaDto() {
        AgendamentoDTO dto = AgendamentoMapper.toDTO(agendamentoDomain);
        assertNotNull(dto);
        assertEquals(agendamentoDomain.getId(), dto.id());
        assertEquals(agendamentoDomain.getDataHora(), dto.dataHora());
        assertEquals(agendamentoDomain.getStatus(), dto.status());
        assertEquals(agendamentoDomain.getServicoId(), dto.servicoId());
        assertEquals(agendamentoDomain.getProfissionalId(), dto.profissionalId());
        assertEquals(agendamentoDomain.getClienteId(), dto.clienteId());
    }

    /**
     * Testa o mapeamento de {@link AgendamentoEntity} (Entidade/Infraestrutura) para {@link Agendamento} (Domínio).
     * Este mapeamento é usado na saída do repositório.
     */
    @Test
    @DisplayName("Deve mapear de Entidade para Domínio")
    void deveMapearDeEntityParaDominio() {
        Agendamento domain = AgendamentoMapper.toDomain(agendamentoEntity);
        assertNotNull(domain);
        assertEquals(agendamentoEntity.getId(), domain.getId());
        assertEquals(agendamentoEntity.getDataHora(), domain.getDataHora());
        assertEquals(agendamentoEntity.getStatus(), domain.getStatus());
        assertEquals(agendamentoEntity.getServicoId(), domain.getServicoId());
        assertEquals(agendamentoEntity.getProfissionalId(), domain.getProfissionalId());
        assertEquals(agendamentoEntity.getClienteId(), domain.getClienteId());
    }

    /**
     * Testa o mapeamento de {@link Agendamento} (Domínio) para {@link AgendamentoEntity} (Entidade/Infraestrutura).
     * Este mapeamento é usado na entrada do repositório (antes de salvar/atualizar).
     */
    @Test
    @DisplayName("Deve mapear de Domínio para Entidade")
    void deveMapearDeDominioParaEntity() {
        AgendamentoEntity entity = AgendamentoMapper.toEntity(agendamentoDomain);
        assertNotNull(entity);
        assertEquals(agendamentoDomain.getId(), entity.getId());
        assertEquals(agendamentoDomain.getDataHora(), entity.getDataHora());
        assertEquals(agendamentoDomain.getStatus(), entity.getStatus());
        assertEquals(agendamentoDomain.getServicoId(), entity.getServicoId());
        assertEquals(agendamentoDomain.getProfissionalId(), entity.getProfissionalId());
        assertEquals(agendamentoDomain.getClienteId(), entity.getClienteId());
    }
}
