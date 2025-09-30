package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.EstabelecimentoDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ProfissionalDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ServicoDTO;
import br.com.postech.agendamentobeleza.domain.vo.Estabelecimento;
import br.com.postech.agendamentobeleza.domain.vo.HorarioFuncionamento;
import br.com.postech.agendamentobeleza.domain.vo.Profissional;
import br.com.postech.agendamentobeleza.domain.vo.Servico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes unitários para {@link ProfissionalMapper}.
 * Garante que a conversão bidirecional entre o Value Object de Domínio ({@link Profissional})
 * e o DTO de Adaptação ({@link ProfissionalDTO}) esteja correta e completa.
 */
@DisplayName("Testes para a classe ProfissionalMapper")
class ProfissionalMapperTest {

    private Profissional profissional;
    private ProfissionalDTO profissionalDTO;

    /**
     * Configuração inicial (setup) executada antes de cada teste.
     * Cria instâncias de objetos complexos (VOs e DTOs) com dados de teste
     * para garantir a consistência dos mapeamentos.
     */
    @BeforeEach
    void setUp() {
        // Criação de objetos LocalTime para o domínio e DTO
        LocalTime horarioAberturaLocalTime = LocalTime.parse("09:00");
        LocalTime horarioFechamentoLocalTime = LocalTime.parse("18:00");

        // Criação dos objetos de domínio HorarioFuncionamento, que aceitam LocalTime
        HorarioFuncionamento horarioAbertura = new HorarioFuncionamento(horarioAberturaLocalTime);
        HorarioFuncionamento horarioFechamento = new HorarioFuncionamento(horarioFechamentoLocalTime);

        Estabelecimento estabelecimento = new Estabelecimento(1L, "Salão Teste", "Rua A", "Cidade B", "Estado C", "12345-678", horarioAbertura, horarioFechamento, Collections.emptyList());

        // Passando os objetos LocalTime para o construtor do EstabelecimentoDTO
        EstabelecimentoDTO estabelecimentoDTO = new EstabelecimentoDTO(1L, "Salão Teste", "Rua A", "Cidade B", "Estado C", "12345-678", horarioAberturaLocalTime, horarioFechamentoLocalTime, Collections.emptyList());

        Servico servico = new Servico(1L, "Corte", "Descrição do corte", 50.0, 1L);
        ServicoDTO servicoDTO = new ServicoDTO(1L, "Corte", "Descrição do corte", 50.0, 1L);

        this.profissional = new Profissional(1L, "Roberto da Silva", estabelecimento, List.of(servico));
        this.profissionalDTO = new ProfissionalDTO(1L, "Roberto da Silva", estabelecimentoDTO, List.of(servicoDTO));
    }

    /**
     * Testa o mapeamento de um {@link ProfissionalDTO} para o Value Object {@link Profissional}.
     * Verifica se os campos de nível superior (nome) e os objetos aninhados (estabelecimento e serviços)
     * foram mapeados corretamente.
     */
    @Test
    @DisplayName("Deve mapear DTO para domínio com sucesso")
    void deveMapearDTOparaDominioComSucesso() {
        Profissional dominio = ProfissionalMapper.toDomain(profissionalDTO);

        assertNotNull(dominio);
        // Verifica o campo simples
        assertEquals(profissionalDTO.nome(), dominio.getNome());
        // Verifica o campo aninhado Estabelecimento
        assertEquals(profissionalDTO.estabelecimento().id(), dominio.getEstabelecimento().getId());
        // Verifica a lista de Serviços
        assertEquals(1, dominio.getServicos().size());
        assertEquals(profissionalDTO.servicos().getFirst().nome(), dominio.getServicos().getFirst().getNome());
    }

    /**
     * Testa o mapeamento do Value Object {@link Profissional} para o DTO {@link ProfissionalDTO}.
     * Verifica se os campos de nível superior e os objetos aninhados (estabelecimento e serviços)
     * foram mapeados corretamente.
     */
    @Test
    @DisplayName("Deve mapear domínio para DTO com sucesso")
    void deveMapearDominioParaDTOComSucesso() {
        ProfissionalDTO dto = ProfissionalMapper.toDTO(profissional);

        assertNotNull(dto);
        // Verifica o campo simples
        assertEquals(profissional.getNome(), dto.nome());
        // Verifica o campo aninhado Estabelecimento
        assertEquals(profissional.getEstabelecimento().getId(), dto.estabelecimento().id());
        // Verifica a lista de Serviços
        assertEquals(1, dto.servicos().size());
        assertEquals(profissional.getServicos().getFirst().getNome(), dto.servicos().getFirst().nome());
    }
}
