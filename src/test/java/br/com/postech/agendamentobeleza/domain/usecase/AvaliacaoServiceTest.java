package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.AvaliacaoDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.AvaliacaoMapper;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.AvaliacaoRepository;
import br.com.postech.agendamentobeleza.domain.vo.Avaliacao;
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
import static org.mockito.Mockito.*;

/**
 * Testes unitários para a classe de serviço {@code AvaliacaoService}.
 *
 * <p>Utiliza {@code @ExtendWith(MockitoExtension.class)} para inicializar mocks
 * e {@code MockedStatic} para simular o comportamento de métodos estáticos do {@code AvaliacaoMapper}.</p>
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes para a classe AvaliacaoService")
class AvaliacaoServiceTest {

    /**
     * Mock do repositório, isolando o serviço da camada de infraestrutura.
     */
    @Mock
    private AvaliacaoRepository repository;

    /**
     * Instância real do serviço a ser testado, com as dependências mocks injetadas.
     */
    @InjectMocks
    private AvaliacaoService service;

    private Avaliacao avaliacao;
    private AvaliacaoDTO avaliacaoDTO;

    /**
     * Configuração inicial executada antes de cada teste.
     * Inicializa os objetos de Domínio (VO) e DTO para uso nos cenários de teste.
     */
    @BeforeEach
    void setUp() {
        this.avaliacao = new Avaliacao(1L, 5, "Ótimo serviço!", 1L, 1L);
        this.avaliacaoDTO = new AvaliacaoDTO(1L, 5, "Ótimo serviço!", 1L, 1L);
    }

    /**
     * Testa a criação de uma avaliação.
     *
     * <p>Simula o mapeamento de DTO -> Domínio e Domínio -> DTO e verifica se o método
     * de persistência do repositório foi chamado.</p>
     */
    @Test
    @DisplayName("Deve criar uma nova avaliação com sucesso")
    void deveCriarAvaliacaoComSucesso() {
        // Usa MockedStatic para simular as chamadas estáticas do AvaliacaoMapper
        try (MockedStatic<AvaliacaoMapper> mockedMapper = mockStatic(AvaliacaoMapper.class)) {
            // Given (Setup Mocks)
            mockedMapper.when(() -> AvaliacaoMapper.toDomain(any(AvaliacaoDTO.class))).thenReturn(avaliacao);
            mockedMapper.when(() -> AvaliacaoMapper.toDTO(any(Avaliacao.class))).thenReturn(avaliacaoDTO);
            when(repository.salvar(any(Avaliacao.class))).thenReturn(avaliacao);

            // When (Executa a ação)
            AvaliacaoDTO resultado = service.criarAvaliacao(avaliacaoDTO);

            // Then (Verifica o resultado e a interação)
            assertNotNull(resultado, "O resultado não deve ser nulo.");
            assertEquals(avaliacaoDTO.nota(), resultado.nota(), "A nota da avaliação deve ser a esperada.");
            verify(repository, times(1)).salvar(any(Avaliacao.class));
            mockedMapper.verify(() -> AvaliacaoMapper.toDomain(avaliacaoDTO), times(1));
            mockedMapper.verify(() -> AvaliacaoMapper.toDTO(avaliacao), times(1));
        }
    }

    /**
     * Testa a listagem de avaliações por ID do estabelecimento.
     *
     * <p>Simula o retorno de uma lista do repositório e verifica se cada item foi mapeado para DTO.</p>
     */
    @Test
    @DisplayName("Deve listar avaliações por estabelecimento com sucesso")
    void deveListarPorEstabelecimentoComSucesso() {
        try (MockedStatic<AvaliacaoMapper> mockedMapper = mockStatic(AvaliacaoMapper.class)) {
            // Given
            mockedMapper.when(() -> AvaliacaoMapper.toDTO(any(Avaliacao.class))).thenReturn(avaliacaoDTO);
            when(repository.listarPorEstabelecimento(1L)).thenReturn(List.of(avaliacao));

            // When
            List<AvaliacaoDTO> resultado = service.listarPorEstabelecimento(1L);

            // Then
            assertFalse(resultado.isEmpty(), "A lista de resultados não deve ser vazia.");
            assertEquals(1, resultado.size(), "Deve retornar um item.");
            assertEquals(avaliacaoDTO, resultado.getFirst(), "O DTO retornado deve ser o esperado.");
            verify(repository, times(1)).listarPorEstabelecimento(1L);
            mockedMapper.verify(() -> AvaliacaoMapper.toDTO(avaliacao), times(1));
        }
    }

    /**
     * Testa o cenário onde não há avaliações para o ID de estabelecimento fornecido.
     * Deve retornar uma lista vazia.
     */
    @Test
    @DisplayName("Deve retornar uma lista vazia se não houver avaliações para o estabelecimento")
    void deveRetornarListaVaziaSeNaoHouverAvaliacoes() {
        try (MockedStatic<AvaliacaoMapper> mockedMapper = mockStatic(AvaliacaoMapper.class)) {
            // Given
            when(repository.listarPorEstabelecimento(99L)).thenReturn(Collections.emptyList());

            // When
            List<AvaliacaoDTO> resultado = service.listarPorEstabelecimento(99L);

            // Then
            assertTrue(resultado.isEmpty(), "A lista deve ser vazia.");
            verify(repository, times(1)).listarPorEstabelecimento(99L);
            // Verifica se o mapper não foi chamado, pois não havia objetos para mapear
            mockedMapper.verifyNoInteractions();
        }
    }

    /**
     * Testa a busca de avaliação por ID.
     *
     * <p>Simula o retorno de um Optional preenchido e verifica o mapeamento para DTO.</p>
     */
    @Test
    @DisplayName("Deve buscar avaliação por ID com sucesso")
    void deveBuscarPorIdComSucesso() {
        try (MockedStatic<AvaliacaoMapper> mockedMapper = mockStatic(AvaliacaoMapper.class)) {
            // Given
            mockedMapper.when(() -> AvaliacaoMapper.toDTO(any(Avaliacao.class))).thenReturn(avaliacaoDTO);
            when(repository.buscarPorId(1L)).thenReturn(Optional.of(avaliacao));

            // When
            AvaliacaoDTO resultado = service.buscarPorId(1L);

            // Then
            assertNotNull(resultado, "O DTO de resultado não deve ser nulo.");
            assertEquals(avaliacaoDTO.id(), resultado.id(), "O ID do resultado deve coincidir.");
            verify(repository, times(1)).buscarPorId(1L);
            mockedMapper.verify(() -> AvaliacaoMapper.toDTO(avaliacao), times(1));
        }
    }

    /**
     * Testa o cenário de busca por ID inexistente.
     * Deve lançar {@code RecursoNaoEncontradoException}.
     */
    @Test
    @DisplayName("Deve lançar exceção ao buscar avaliação inexistente")
    void deveLancarExcecaoQuandoAvaliacaoNaoExiste() {
        // Given
        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(RecursoNaoEncontradoException.class, () -> service.buscarPorId(99L));
        verify(repository, times(1)).buscarPorId(99L);
    }

    /**
     * Testa a atualização de uma avaliação.
     *
     * <p>Verifica a existência, simula o mapeamento DTO → Domínio, chama o repositório para salvar
     * e simula o mapeamento de retorno Domínio → DTO.</p>
     */
    @Test
    @DisplayName("Deve atualizar uma avaliação com sucesso")
    void deveAtualizarAvaliacaoComSucesso() {
        AvaliacaoDTO dtoAtualizado = new AvaliacaoDTO(1L, 4, "Bom serviço.", 1L, 1L);
        Avaliacao avaliacaoAtualizada = new Avaliacao(1L, 4, "Bom serviço.", 1L, 1L);

        // Given
        when(repository.buscarPorId(1L)).thenReturn(Optional.of(avaliacao));
        when(repository.atualizar(any(Avaliacao.class))).thenReturn(avaliacaoAtualizada);

        try (MockedStatic<AvaliacaoMapper> mockedMapper = mockStatic(AvaliacaoMapper.class)) {
            mockedMapper.when(() -> AvaliacaoMapper.toDomain(any(AvaliacaoDTO.class))).thenReturn(avaliacaoAtualizada);
            mockedMapper.when(() -> AvaliacaoMapper.toDTO(any(Avaliacao.class))).thenReturn(dtoAtualizado);

            // When
            AvaliacaoDTO resultado = service.atualizar(1L, dtoAtualizado);

            // Then
            assertNotNull(resultado, "O resultado não deve ser nulo.");
            assertEquals(dtoAtualizado.nota(), resultado.nota(), "A nota deve refletir a atualização.");
            verify(repository, times(1)).buscarPorId(1L);
            verify(repository, times(1)).atualizar(any(Avaliacao.class));
            mockedMapper.verify(() -> AvaliacaoMapper.toDomain(dtoAtualizado), times(1));
            mockedMapper.verify(() -> AvaliacaoMapper.toDTO(avaliacaoAtualizada), times(1));
        }
    }

    /**
     * Testa o cenário de atualização de avaliação inexistente.
     * Deve lançar {@code RecursoNaoEncontradoException} e não chamar o método de atualização do repositório.
     */
    @Test
    @DisplayName("Deve lançar exceção ao tentar atualizar uma avaliação inexistente")
    void deveLancarExcecaoAoAtualizarAvaliacaoInexistente() {
        // Given
        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());
        AvaliacaoDTO dtoAtualizado = new AvaliacaoDTO(99L, 4, "Bom serviço.", 1L, 1L);

        // When & Then
        assertThrows(RecursoNaoEncontradoException.class, () -> service.atualizar(99L, dtoAtualizado));
        verify(repository, times(1)).buscarPorId(99L);
        verify(repository, never()).atualizar(any(Avaliacao.class));
    }

    /**
     * Testa a exclusão de uma avaliação.
     * Verifica apenas se o método de deleção do repositório foi chamado.
     */
    @Test
    @DisplayName("Deve deletar uma avaliação com sucesso")
    void deveDeletarAvaliacaoComSucesso() {
        // Given
        doNothing().when(repository).deletar(1L);

        // When
        service.deletar(1L);

        // Then
        verify(repository, times(1)).deletar(1L);
    }

    /**
     * Testa o cenário onde o repositório lança uma exceção ao tentar deletar um recurso inexistente.
     * Deve propagar a {@code RecursoNaoEncontradoException}.
     */
    @Test
    @DisplayName("Deve lançar exceção ao tentar deletar uma avaliação inexistente")
    void deveLancarExcecaoAoTentarDeletarAvaliacaoInexistente() {
        // Given
        doThrow(new RecursoNaoEncontradoException("Avaliação não encontrada com o ID: " + 99L))
                .when(repository).deletar(99L);

        // When & Then
        assertThrows(RecursoNaoEncontradoException.class, () -> service.deletar(99L));
        verify(repository, times(1)).deletar(99L);
    }
}
