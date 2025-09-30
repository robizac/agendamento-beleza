package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.EstabelecimentoDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.EstabelecimentoMapper;
import br.com.postech.agendamentobeleza.domain.vo.Estabelecimento;
import br.com.postech.agendamentobeleza.domain.exception.EstabelecimentoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.EstabelecimentoRepository;
import br.com.postech.agendamentobeleza.domain.vo.HorarioFuncionamento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Classe de testes unitários para {@link EstabelecimentoService}.
 *
 * <p>Utiliza {@code @ExtendWith(MockitoExtension.class)} para inicializar os mocks.
 * O objetivo é testar a lógica de negócio contida no serviço, isolando-a das
 * dependências externas (Repository e Mapper) através de mocks.</p>
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes para a classe EstabelecimentoService")
class EstabelecimentoServiceTest {

    /** Mock do repositório, que simula a camada de acesso a dados. */
    @Mock
    private EstabelecimentoRepository repository;

    /** Instância do serviço a ser testada, com as dependências mockadas injetadas. */
    @InjectMocks
    private EstabelecimentoService service;

    /** Objeto de Domínio (Value Object) base para os testes. */
    private Estabelecimento estabelecimento;

    /** Objeto de Transferência de Dados (DTO) base para os testes. */
    private EstabelecimentoDTO estabelecimentoDTO;

    /**
     * Configuração inicial (setup) executada antes de cada método de teste.
     * Inicializa os objetos de domínio e DTO padrão com dados consistentes.
     */
    @BeforeEach
    void setUp() {
        this.estabelecimento = new Estabelecimento(1L, "Salão do Zé", "Rua A", "Cidade B", "Estado C", "12345678",
                new HorarioFuncionamento(LocalTime.of(8, 0)), new HorarioFuncionamento(LocalTime.of(18, 0)), Collections.emptyList());
        this.estabelecimentoDTO = new EstabelecimentoDTO(1L, "Salão do Zé", "Rua A", "Cidade B", "Estado C", "12345678",
                LocalTime.of(8, 0), LocalTime.of(18, 0), Collections.emptyList());
    }

    /**
     * Testa o cenário de sucesso para a criação de um novo estabelecimento.
     *
     * <p>Verifica se o DTO de entrada é mapeado para o Domínio, salvo no repositório,
     * e se o resultado é mapeado de volta para DTO. Utiliza {@code MockedStatic}
     * para simular o comportamento do Mapper estático.</p>
     */
    @Test
    @DisplayName("Deve salvar um estabelecimento com sucesso")
    void deveSalvarEstabelecimentoComSucesso() {
        try (MockedStatic<EstabelecimentoMapper> mockedMapper = mockStatic(EstabelecimentoMapper.class)) {
            // Setup do Mapper: DTO → Domínio e Domínio → DTO
            mockedMapper.when(() -> EstabelecimentoMapper.toDomain(any(EstabelecimentoDTO.class))).thenReturn(estabelecimento);
            mockedMapper.when(() -> EstabelecimentoMapper.toDTO(any(Estabelecimento.class))).thenReturn(estabelecimentoDTO);

            // Setup do Repository
            when(repository.salvar(any(Estabelecimento.class))).thenReturn(estabelecimento);

            // Ação
            EstabelecimentoDTO resultado = service.salvarEstabelecimento(estabelecimentoDTO);

            // Verificação
            assertNotNull(resultado);
            assertEquals(estabelecimentoDTO.nome(), resultado.nome());
            verify(repository, times(1)).salvar(any(Estabelecimento.class));
            mockedMapper.verify(() -> EstabelecimentoMapper.toDomain(estabelecimentoDTO), times(1));
            mockedMapper.verify(() -> EstabelecimentoMapper.toDTO(estabelecimento), times(1));
        }
    }

    /**
     * Testa o cenário de sucesso para a listagem de todos os estabelecimentos.
     *
     * <p>Verifica se o repositório é chamado e se cada objeto de Domínio retornado
     * é mapeado corretamente para um DTO.</p>
     */
    @Test
    @DisplayName("Deve listar todos os estabelecimentos")
    void deveListarEstabelecimentosComSucesso() {
        try (MockedStatic<EstabelecimentoMapper> mockedMapper = mockStatic(EstabelecimentoMapper.class)) {
            // Setup do Mapper: Domínio -> DTO
            mockedMapper.when(() -> EstabelecimentoMapper.toDTO(any(Estabelecimento.class))).thenReturn(estabelecimentoDTO);

            // Setup do Repository
            when(repository.listarTodos()).thenReturn(List.of(estabelecimento));

            // Ação
            List<EstabelecimentoDTO> resultado = service.listarEstabelecimentos();

            // Verificação
            assertFalse(resultado.isEmpty());
            assertEquals(1, resultado.size());
            assertEquals(estabelecimentoDTO, resultado.getFirst());
            verify(repository, times(1)).listarTodos();
            mockedMapper.verify(() -> EstabelecimentoMapper.toDTO(estabelecimento), times(1));
        }
    }

    /**
     * Testa se o serviço retorna uma lista vazia quando o repositório não encontra dados.
     */
    @Test
    @DisplayName("Deve retornar uma lista vazia se não houver estabelecimentos")
    void deveRetornarListaVaziaSeNaoHouverEstabelecimentos() {
        // Setup do Repository
        when(repository.listarTodos()).thenReturn(Collections.emptyList());

        // Ação
        List<EstabelecimentoDTO> resultado = service.listarEstabelecimentos();

        // Verificação
        assertTrue(resultado.isEmpty());
        verify(repository, times(1)).listarTodos();
    }

    /**
     * Testa a busca de um estabelecimento por um ID existente.
     *
     * <p>Verifica a chamada ao repositório e o mapeamento correto do Domínio para DTO.</p>
     */
    @Test
    @DisplayName("Deve obter um estabelecimento por ID")
    void deveObterEstabelecimentoPorIdComSucesso() {
        try (MockedStatic<EstabelecimentoMapper> mockedMapper = mockStatic(EstabelecimentoMapper.class)) {
            // Setup do Mapper: Domínio -> DTO
            mockedMapper.when(() -> EstabelecimentoMapper.toDTO(any(Estabelecimento.class))).thenReturn(estabelecimentoDTO);

            // Setup do Repository
            when(repository.buscarPorId(1L)).thenReturn(Optional.of(estabelecimento));

            // Ação
            EstabelecimentoDTO resultado = service.obterEstabelecimentoPorId(1L);

            // Verificação
            assertNotNull(resultado);
            assertEquals(estabelecimentoDTO.id(), resultado.id());
            verify(repository, times(1)).buscarPorId(1L);
            mockedMapper.verify(() -> EstabelecimentoMapper.toDTO(estabelecimento), times(1));
        }
    }

    /**
     * Testa o lançamento da exceção {@link EstabelecimentoNaoEncontradoException}
     * quando se tenta obter um ID inexistente.
     */
    @Test
    @DisplayName("Deve lançar exceção ao obter estabelecimento inexistente")
    void deveLancarExcecaoQuandoEstabelecimentoNaoExiste() {
        // Setup do Repository: retorna Optional.empty()
        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());

        // Verificação: Assert que a exceção correta é lançada
        assertThrows(EstabelecimentoNaoEncontradoException.class, () -> service.obterEstabelecimentoPorId(99L));
        verify(repository, times(1)).buscarPorId(99L);
    }

    /**
     * Testa o cenário de sucesso para a atualização de um estabelecimento.
     *
     * <p>O teste simula a busca do objeto existente, a aplicação das atualizações
     * e a chamada do método salvar do repositório. O mapeamento é mockado.</p>
     */
    @Test
    @DisplayName("Deve atualizar um estabelecimento com sucesso")
    void deveAtualizarEstabelecimentoComSucesso() {
        // Dados mockados para atualização
        EstabelecimentoDTO dtoAtualizado = new EstabelecimentoDTO(1L, "Salão Atualizado", "Rua Nova", "Cidade Nova", "Estado Novo", "87654321",
                LocalTime.of(9, 0), LocalTime.of(19, 0), List.of("foto1", "foto2"));
        Estabelecimento estabelecimentoAtualizadoDomain = new Estabelecimento(1L, "Salão Atualizado", "Rua Nova", "Cidade Nova", "Estado Novo", "87654321",
                new HorarioFuncionamento(LocalTime.of(9, 0)), new HorarioFuncionamento(LocalTime.of(19, 0)), List.of("foto1", "foto2"));

        try (MockedStatic<EstabelecimentoMapper> mockedMapper = mockStatic(EstabelecimentoMapper.class)) {
            // Setup do Repository
            when(repository.buscarPorId(1L)).thenReturn(Optional.of(estabelecimento));
            when(repository.salvar(any(Estabelecimento.class))).thenReturn(estabelecimentoAtualizadoDomain);
            // Setup do Mapper
            mockedMapper.when(() -> EstabelecimentoMapper.toDTO(any(Estabelecimento.class))).thenReturn(dtoAtualizado);

            // Ação
            EstabelecimentoDTO resultado = service.atualizarEstabelecimento(1L, dtoAtualizado);

            // Verificação
            assertNotNull(resultado);
            assertEquals(dtoAtualizado.nome(), resultado.nome());
            assertEquals(dtoAtualizado.rua(), resultado.rua());
            verify(repository, times(1)).buscarPorId(1L);
            // Verifica que o método salvar foi chamado com o objeto atualizado
            verify(repository, times(1)).salvar(any(Estabelecimento.class));
            mockedMapper.verify(() -> EstabelecimentoMapper.toDTO(estabelecimentoAtualizadoDomain), times(1));
        }
    }

    /**
     * Testa o lançamento da exceção {@link EstabelecimentoNaoEncontradoException}
     * ao tentar atualizar um ID que não existe.
     *
     * <p>Verifica que o método {@code salvar} do repositório nunca é chamado.</p>
     */
    @Test
    @DisplayName("Deve lançar exceção ao tentar atualizar um estabelecimento inexistente")
    void deveLancarExcecaoAoAtualizarEstabelecimentoInexistente() {
        // Dados de atualização (não importa o conteúdo, apenas o ID)
        EstabelecimentoDTO dtoAtualizado = new EstabelecimentoDTO(99L, "Inexistente", "", "", "", "", LocalTime.of(0, 0), LocalTime.of(0, 0), Collections.emptyList());

        // Setup do Repository: não encontra o ID
        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());

        // Verificação
        assertThrows(EstabelecimentoNaoEncontradoException.class, () -> service.atualizarEstabelecimento(99L, dtoAtualizado));
        verify(repository, times(1)).buscarPorId(99L);
        verify(repository, never()).salvar(any(Estabelecimento.class));
    }

    /**
     * Testa o cenário de sucesso para a deleção de um estabelecimento por ID.
     *
     * <p>Verifica apenas se o método {@code deletar} do repositório foi chamado com o ID correto.</p>
     */
    @Test
    @DisplayName("Deve deletar um estabelecimento por ID")
    void deveDeletarEstabelecimentoComSucesso() {
        // Setup do Repository (void method)
        doNothing().when(repository).deletar(1L);

        // Ação
        service.deletarEstabelecimento(1L);

        // Verificação
        verify(repository, times(1)).deletar(1L);
    }
}
