package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.AgendamentoDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.AgendamentoMapper;

import br.com.postech.agendamentobeleza.domain.vo.StatusAgendamento;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.AgendamentoRepository;
import br.com.postech.agendamentobeleza.domain.vo.Agendamento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para a classe de serviço {@link AgendamentoService}.
 *
 * <p>Utiliza o {@code MockitoExtension} para inicializar Mocks e injetar
 * dependências. O foco é garantir que as regras de negócio e a interação
 * com o {@link AgendamentoRepository} e {@link AgendamentoMapper} ocorram conforme o esperado.</p>
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes para a classe AgendamentoService")
class AgendamentoServiceTest {

    /**
     * Mock do repositório de agendamentos. Simula as interações com a camada de dados.
     */
    @Mock
    private AgendamentoRepository repository;

    /**
     * Instância da classe a ser testada, com os Mocks injetados.
     */
    @InjectMocks
    private AgendamentoService service;

    private Agendamento agendamento;
    private AgendamentoDTO agendamentoDTO;
    private LocalDateTime dataAtual;

    /**
     * Configuração inicial executada antes de cada teste.
     * <p>Inicializa a data base e os objetos padrão de Domínio e DTO.</p>
     */
    @BeforeEach
    void setUp() {
        dataAtual = LocalDateTime.of(2025, 1, 10, 10, 0);
        this.agendamento = new Agendamento(
                1L, dataAtual, StatusAgendamento.PENDENTE, 1L, 1L, 1L
        );
        this.agendamentoDTO = new AgendamentoDTO(
                1L, dataAtual, StatusAgendamento.PENDENTE, 1L, 1L, 1L
        );
    }

    /**
     * Testa o fluxo completo de agendamento de um novo serviço.
     *
     * <p>Verifica se o DTO é convertido para Domínio, se o repositório é chamado para salvar,
     * e se o resultado do Domínio é convertido de volta para DTO.</p>
     */
    @Test
    @DisplayName("Deve agendar um novo serviço com sucesso")
    void deveAgendarComSucesso() {
        // Mocking de métodos estáticos do Mapper para isolar a lógica de mapeamento
        try (MockedStatic<AgendamentoMapper> mockedStatic = mockStatic(AgendamentoMapper.class)) {
            mockedStatic.when(() -> AgendamentoMapper.toDomain(any(AgendamentoDTO.class))).thenReturn(agendamento);
            mockedStatic.when(() -> AgendamentoMapper.toDTO(any(Agendamento.class))).thenReturn(agendamentoDTO);

            when(repository.agendar(any(Agendamento.class))).thenReturn(agendamento);

            AgendamentoDTO resultado = service.agendar(agendamentoDTO);

            assertNotNull(resultado);
            assertEquals(agendamentoDTO.dataHora(), resultado.dataHora());
            verify(repository, times(1)).agendar(any(Agendamento.class));
            mockedStatic.verify(() -> AgendamentoMapper.toDomain(agendamentoDTO), times(1));
            mockedStatic.verify(() -> AgendamentoMapper.toDTO(agendamento), times(1));
        }
    }

    /**
     * Testa a listagem de agendamentos.
     *
     * <p>Verifica se o repositório retorna uma lista, e se cada item de Domínio
     * é mapeado corretamente para DTO.</p>
     */
    @Test
    @DisplayName("Deve listar todos os agendamentos")
    void deveListarTodosOsAgendamentos() {
        try (MockedStatic<AgendamentoMapper> mockedStatic = mockStatic(AgendamentoMapper.class)) {
            mockedStatic.when(() -> AgendamentoMapper.toDTO(any(Agendamento.class))).thenReturn(agendamentoDTO);

            when(repository.listarTodos()).thenReturn(List.of(agendamento));

            List<AgendamentoDTO> resultado = service.listarTodos();

            assertFalse(resultado.isEmpty());
            assertEquals(1, resultado.size());
            assertEquals(agendamentoDTO, resultado.getFirst());
            verify(repository, times(1)).listarTodos();
            mockedStatic.verify(() -> AgendamentoMapper.toDTO(agendamento), times(1));
        }
    }

    /**
     * Testa o cenário onde o repositório retorna uma lista vazia.
     *
     * <p>Garante que o serviço retorna uma lista vazia e o Mapper não é chamado.</p>
     */
    @Test
    @DisplayName("Deve retornar lista vazia quando não há agendamentos")
    void deveRetornarListaVaziaQuandoNaoHaAgendamentos() {
        try (MockedStatic<AgendamentoMapper> mockedStatic = mockStatic(AgendamentoMapper.class)) {
            when(repository.listarTodos()).thenReturn(Collections.emptyList());

            List<AgendamentoDTO> resultado = service.listarTodos();

            assertTrue(resultado.isEmpty());
            verify(repository, times(1)).listarTodos();
            mockedStatic.verifyNoInteractions();
        }
    }

    /**
     * Testa a busca por ID para um recurso existente.
     *
     * <p>Verifica se o repositório retorna o {@code Optional.of(Agendamento)} e se é mapeado
     * corretamente para DTO.</p>
     */
    @Test
    @DisplayName("Deve buscar um agendamento por ID com sucesso")
    void deveBuscarPorIdComSucesso() {
        try (MockedStatic<AgendamentoMapper> mockedStatic = mockStatic(AgendamentoMapper.class)) {
            mockedStatic.when(() -> AgendamentoMapper.toDTO(any(Agendamento.class))).thenReturn(agendamentoDTO);

            when(repository.buscarPorId(1L)).thenReturn(Optional.of(agendamento));

            AgendamentoDTO resultado = service.buscarPorId(1L);

            assertNotNull(resultado);
            assertEquals(agendamentoDTO.id(), resultado.id());
            verify(repository, times(1)).buscarPorId(1L);
            mockedStatic.verify(() -> AgendamentoMapper.toDTO(agendamento), times(1));
        }
    }

    /**
     * Testa a busca por ID para um recurso inexistente.
     *
     * <p>Deve lançar {@link RecursoNaoEncontradoException} quando o repositório retorna {@code Optional.empty()}.</p>
     */
    @Test
    @DisplayName("Deve lançar exceção ao buscar agendamento inexistente")
    void deveLancarExcecaoQuandoAgendamentoNaoExiste() {
        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class, () -> service.buscarPorId(99L));
        verify(repository, times(1)).buscarPorId(99L);
    }

    /**
     * Testa a funcionalidade de reagendamento.
     *
     * <p>Verifica se o recurso é encontrado, se a data é atualizada no objeto Domínio,
     * se o repositório é chamado para persistir a mudança e se o resultado é mapeado.</p>
     */
    @Test
    @DisplayName("Deve reagendar um agendamento com sucesso")
    void deveReagendarComSucesso() {
        // Objeto simulando o estado inicial (encontrado)
        Agendamento agendamentoConfirmado = new Agendamento(
                1L, dataAtual, StatusAgendamento.CONFIRMADO, 1L, 1L, 1L
        );
        LocalDateTime novaData = dataAtual.plusDays(2);
        // Objeto simulando o estado final (retornado pelo repositório após o update)
        Agendamento agendamentoAtualizado = new Agendamento(
                1L, novaData, StatusAgendamento.CONFIRMADO, 1L, 1L, 1L
        );
        AgendamentoDTO agendamentoAtualizadoDTO = new AgendamentoDTO(
                1L, novaData, StatusAgendamento.CONFIRMADO, 1L, 1L, 1L
        );

        when(repository.buscarPorId(1L)).thenReturn(Optional.of(agendamentoConfirmado));
        when(repository.reagendar(any(Agendamento.class))).thenReturn(agendamentoAtualizado);

        try (MockedStatic<AgendamentoMapper> mockedStatic = mockStatic(AgendamentoMapper.class)) {
            mockedStatic.when(() -> AgendamentoMapper.toDTO(any(Agendamento.class))).thenReturn(agendamentoAtualizadoDTO);

            AgendamentoDTO resultado = service.reagendar(1L, novaData);

            assertNotNull(resultado);
            assertEquals(novaData, resultado.dataHora());
            verify(repository, times(1)).buscarPorId(1L);
            verify(repository, times(1)).reagendar(any(Agendamento.class));
            mockedStatic.verify(() -> AgendamentoMapper.toDTO(agendamentoAtualizado), times(1));
        }
    }

    /**
     * Testa o reagendamento de um recurso inexistente.
     *
     * <p>Deve lançar {@link RecursoNaoEncontradoException}.</p>
     */
    @Test
    @DisplayName("Deve lançar exceção ao tentar reagendar agendamento inexistente")
    void deveLancarExcecaoAoReagendarQuandoNaoExiste() {
        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class, () -> service.reagendar(99L, LocalDateTime.now()));
        verify(repository, times(1)).buscarPorId(99L);
    }

    /**
     * Testa o cancelamento de um agendamento.
     *
     * <p>Verifica se o status é alterado para {@code CANCELADO}, se o repositório é chamado
     * e se o resultado é mapeado.</p>
     */
    @Test
    @DisplayName("Deve cancelar um agendamento com sucesso")
    void deveCancelarAgendamentoComSucesso() {
        // Objeto simulando o estado final (retornado pelo repositório após o cancelamento)
        Agendamento agendamentoCancelado = new Agendamento(
                1L, agendamento.getDataHora(), StatusAgendamento.CANCELADO, 1L, 1L, 1L
        );
        AgendamentoDTO agendamentoCanceladoDTO = new AgendamentoDTO(
                1L, agendamento.getDataHora(), StatusAgendamento.CANCELADO, 1L, 1L, 1L
        );

        when(repository.buscarPorId(1L)).thenReturn(Optional.of(agendamento));
        when(repository.cancelar(any(Agendamento.class))).thenReturn(agendamentoCancelado);

        try (MockedStatic<AgendamentoMapper> mockedStatic = mockStatic(AgendamentoMapper.class)) {
            mockedStatic.when(() -> AgendamentoMapper.toDTO(any(Agendamento.class))).thenReturn(agendamentoCanceladoDTO);

            AgendamentoDTO resultado = service.cancelar(1L);

            assertNotNull(resultado);
            assertEquals(StatusAgendamento.CANCELADO, resultado.status());
            verify(repository, times(1)).buscarPorId(1L);
            verify(repository, times(1)).cancelar(any(Agendamento.class));
            mockedStatic.verify(() -> AgendamentoMapper.toDTO(agendamentoCancelado), times(1));
        }
    }

    /**
     * Testa o cancelamento de um recurso inexistente.
     *
     * <p>Deve lançar {@link RecursoNaoEncontradoException}.</p>
     */
    @Test
    @DisplayName("Deve lançar exceção ao tentar cancelar agendamento inexistente")
    void deveLancarExcecaoAoCancelarQuandoNaoExiste() {
        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class, () -> service.cancelar(99L));
        verify(repository, times(1)).buscarPorId(99L);
    }
}
