package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.ServicoDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.ServicoMapper;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.ServicoRepository;
import br.com.postech.agendamentobeleza.domain.vo.Servico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes para a classe ServicoService")
class ServicoServiceTest {

    @Mock
    private ServicoRepository repository;

    @InjectMocks
    private ServicoService service;

    private Servico servico;
    private ServicoDTO servicoDTO;

    @BeforeEach
    void setUp() {
        this.servico = new Servico(1L, "Corte de Cabelo", "Corte unissex", 50.0, 1L);
        this.servicoDTO = new ServicoDTO(1L, "Corte de Cabelo", "Corte unissex", 50.0, 1L);
    }

    @Test
    @DisplayName("Deve cadastrar um serviço com sucesso")
    void deveCadastrarServicoComSucesso() {
        try (MockedStatic<ServicoMapper> mockedMapper = mockStatic(ServicoMapper.class)) {
            mockedMapper.when(() -> ServicoMapper.toDomain(any(ServicoDTO.class))).thenReturn(servico);
            mockedMapper.when(() -> ServicoMapper.toDTO(any(Servico.class), anyLong())).thenReturn(servicoDTO);

            when(repository.salvar(any(Servico.class))).thenReturn(servico);

            ServicoDTO resultado = service.cadastrar(servicoDTO);

            assertNotNull(resultado);
            assertEquals(servicoDTO.nome(), resultado.nome());
            verify(repository, times(1)).salvar(any(Servico.class));
            mockedMapper.verify(() -> ServicoMapper.toDomain(servicoDTO), times(1));
            mockedMapper.verify(() -> ServicoMapper.toDTO(servico, servicoDTO.estabelecimentoId()), times(1));
        }
    }

    @Test
    @DisplayName("Deve listar todos os serviços")
    void deveListarTodosServicosComSucesso() {
        try (MockedStatic<ServicoMapper> mockedMapper = mockStatic(ServicoMapper.class)) {
            mockedMapper.when(() -> ServicoMapper.toDTO(any(Servico.class), anyLong())).thenReturn(servicoDTO);

            when(repository.listarTodos()).thenReturn(List.of(servico));

            List<ServicoDTO> resultado = service.listarTodos();

            assertFalse(resultado.isEmpty());
            assertEquals(1, resultado.size());
            assertEquals(servicoDTO.nome(), resultado.getFirst().nome());
            verify(repository, times(1)).listarTodos();
            mockedMapper.verify(() -> ServicoMapper.toDTO(servico, servico.getEstabelecimentoId()), times(1));
        }
    }

    @Test
    @DisplayName("Deve retornar uma lista vazia se não houver serviços")
    void deveRetornarListaVaziaSeNaoHouverServicos() {
        when(repository.listarTodos()).thenReturn(Collections.emptyList());

        List<ServicoDTO> resultado = service.listarTodos();

        assertTrue(resultado.isEmpty());
        verify(repository, times(1)).listarTodos();
    }

    @Test
    @DisplayName("Deve buscar um serviço por ID com sucesso")
    void deveBuscarServicoPorIdComSucesso() {
        try (MockedStatic<ServicoMapper> mockedMapper = mockStatic(ServicoMapper.class)) {
            mockedMapper.when(() -> ServicoMapper.toDTO(any(Servico.class), anyLong())).thenReturn(servicoDTO);

            when(repository.buscarPorId(1L)).thenReturn(Optional.of(servico));

            ServicoDTO resultado = service.buscarPorId(1L);

            assertNotNull(resultado);
            assertEquals(servicoDTO.id(), resultado.id());
            verify(repository, times(1)).buscarPorId(1L);
            mockedMapper.verify(() -> ServicoMapper.toDTO(servico, servico.getEstabelecimentoId()), times(1));
        }
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar serviço inexistente")
    void deveLancarExcecaoQuandoServicoInexistente() {
        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> service.buscarPorId(99L));
        verify(repository, times(1)).buscarPorId(99L);
    }

    @Test
    @DisplayName("Deve atualizar um serviço com sucesso")
    void deveAtualizarServicoComSucesso() {
        Servico servicoAtualizado = new Servico(1L, "Barba", "Barba desenhada", 30.0, 1L);
        ServicoDTO dtoAtualizado = new ServicoDTO(1L, "Barba", "Barba desenhada", 30.0, 1L);

        try (MockedStatic<ServicoMapper> mockedMapper = mockStatic(ServicoMapper.class)) {
            mockedMapper.when(() -> ServicoMapper.toDTO(any(Servico.class), anyLong())).thenReturn(dtoAtualizado);

            when(repository.buscarPorId(1L)).thenReturn(Optional.of(servico));
            when(repository.atualizar(any(Servico.class))).thenReturn(servicoAtualizado);

            ServicoDTO resultado = service.atualizar(1L, dtoAtualizado);

            assertNotNull(resultado);
            assertEquals("Barba", resultado.nome());
            assertEquals("Barba desenhada", resultado.descricao());
            assertEquals(30.0, resultado.preco());
            verify(repository, times(1)).buscarPorId(1L);
            verify(repository, times(1)).atualizar(any(Servico.class));
            mockedMapper.verify(() -> ServicoMapper.toDTO(servicoAtualizado, dtoAtualizado.estabelecimentoId()), times(1));
        }
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar atualizar um serviço inexistente")
    void deveLancarExcecaoAoAtualizarServicoInexistente() {
        ServicoDTO dtoAtualizado = new ServicoDTO(99L, "Barba", "Barba desenhada", 30.0, 1L);

        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> service.atualizar(99L, dtoAtualizado));
        verify(repository, times(1)).buscarPorId(99L);
        verify(repository, never()).atualizar(any(Servico.class));
    }

    @Test
    @DisplayName("Deve deletar um serviço por ID com sucesso")
    void deveDeletarServicoPorIdComSucesso() {
        doNothing().when(repository).deletar(1L);

        service.deletar(1L);

        verify(repository, times(1)).deletar(1L);
    }
}
