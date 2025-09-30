package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.AvaliacaoDTO;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.usecase.AvaliacaoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes de integração leves para a camada de Controller ({@code AvaliacaoController}).
 *
 * <p>Utiliza {@code @WebMvcTest} para focar apenas nos componentes Spring MVC,
 * garantindo que apenas a camada web seja carregada.</p>
 */
@WebMvcTest(AvaliacaoController.class)
@DisplayName("Testes para a classe AvaliacaoController")
class AvaliacaoControllerTest {

    /**
     * Objeto simulado para realizar requisições HTTP para o Controller.
     */
    private final MockMvc mockMvc;

    /**
     * Utilizado para converter objetos Java em JSON (para o corpo da requisição).
     */
    private final ObjectMapper objectMapper;

    /**
     * Mock do serviço de domínio ({@code AvaliacaoService}). O controlador
     * irá interagir com este mock em vez da implementação real.
     */
    @MockBean
    private final AvaliacaoService service;

    private AvaliacaoDTO avaliacaoDTO;

    /**
     * Injeção de dependências via construtor, necessária para o {@code @WebMvcTest}.
     */
    @Autowired
    public AvaliacaoControllerTest(MockMvc mockMvc, ObjectMapper objectMapper, AvaliacaoService service) {
        this.mockMvc = mockMvc;
        this.objectMapper = objectMapper;
        this.service = service;
    }

    /**
     * Configuração inicial executada antes de cada teste.
     * Inicializa um DTO de avaliação padrão para uso nos testes.
     */
    @BeforeEach
    void setUp() {
        this.avaliacaoDTO = new AvaliacaoDTO(1L, 5, "Ótimo serviço!", 1L, 1L);
    }

    /**
     * Testa o endpoint POST /avaliacoes.
     * Verifica se o serviço é chamado e se a resposta HTTP é 201 Created.
     */
    @Test
    @DisplayName("Deve criar uma nova avaliação e retornar status 201 Created")
    void deveCriarAvaliacaoComSucesso() throws Exception {
        // Simula o comportamento do serviço ao salvar
        when(service.criarAvaliacao(any(AvaliacaoDTO.class))).thenReturn(avaliacaoDTO);

        mockMvc.perform(post("/avaliacoes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(avaliacaoDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(avaliacaoDTO.id()))
                .andExpect(jsonPath("$.nota").value(avaliacaoDTO.nota()));

        // Verifica se o método do serviço foi chamado exatamente uma vez
        verify(service, times(1)).criarAvaliacao(any(AvaliacaoDTO.class));
    }

    /**
     * Testa o endpoint GET /avaliacoes com o parâmetro estabelecimentoId.
     * Verifica se o serviço é chamado e se a resposta HTTP é 200 OK com o conteúdo esperado.
     */
    @Test
    @DisplayName("Deve listar avaliações por estabelecimento e retornar status 200 OK")
    void deveListarAvaliacoesPorEstabelecimento() throws Exception {
        // Simula o comportamento do serviço ao listar
        when(service.listarPorEstabelecimento(1L)).thenReturn(List.of(avaliacaoDTO));

        mockMvc.perform(get("/avaliacoes").param("estabelecimentoId", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(avaliacaoDTO.id()));

        verify(service, times(1)).listarPorEstabelecimento(1L);
    }

    /**
     * Testa o endpoint GET /avaliacoes/{id}.
     * Verifica o retorno de uma avaliação existente com status 200 OK.
     */
    @Test
    @DisplayName("Deve buscar avaliação por ID e retornar status 200 OK")
    void deveBuscarAvaliacaoPorIdComSucesso() throws Exception {
        when(service.buscarPorId(1L)).thenReturn(avaliacaoDTO);

        mockMvc.perform(get("/avaliacoes/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(avaliacaoDTO.id()));
    }

    /**
     * Testa o cenário de erro no endpoint GET /avaliacoes/{id}.
     * Verifica se o tratamento de exceção retorna status 404 Not Found.
     */
    @Test
    @DisplayName("Deve retornar status 404 Not Found ao buscar avaliação inexistente")
    void deveRetornar404AoBuscarAvaliacaoInexistente() throws Exception {
        // Simula a exceção de recurso não encontrado
        when(service.buscarPorId(99L)).thenThrow(new RecursoNaoEncontradoException("Avaliação não encontrada"));

        mockMvc.perform(get("/avaliacoes/{id}", 99L))
                .andExpect(status().isNotFound());
    }

    /**
     * Testa o endpoint PUT /avaliacoes/{id}.
     * Verifica se o serviço de atualização é chamado e se o status é 200 OK.
     */
    @Test
    @DisplayName("Deve atualizar uma avaliação e retornar status 200 OK")
    void deveAtualizarAvaliacaoComSucesso() throws Exception {
        AvaliacaoDTO dtoAtualizado = new AvaliacaoDTO(1L, 4, "Bom serviço.", 1L, 1L);
        // Utiliza eq() para o ID e any() para o corpo do DTO
        when(service.atualizar(eq(1L), any(AvaliacaoDTO.class))).thenReturn(dtoAtualizado);

        mockMvc.perform(put("/avaliacoes/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dtoAtualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nota").value(dtoAtualizado.nota()))
                .andExpect(jsonPath("$.comentario").value(dtoAtualizado.comentario()));

        verify(service, times(1)).atualizar(eq(1L), any(AvaliacaoDTO.class));
    }

    /**
     * Testa o cenário de erro no endpoint PUT /avaliacoes/{id}.
     * Verifica se o tratamento de exceção retorna status 404 Not Found.
     */
    @Test
    @DisplayName("Deve retornar status 404 Not Found ao tentar atualizar avaliação inexistente")
    void deveRetornar404AoAtualizarAvaliacaoInexistente() throws Exception {
        AvaliacaoDTO dtoAtualizado = new AvaliacaoDTO(99L, 4, "Bom serviço.", 1L, 1L);
        // Simula a exceção de recurso não encontrado
        when(service.atualizar(eq(99L), any(AvaliacaoDTO.class))).thenThrow(new RecursoNaoEncontradoException("Avaliação não encontrada"));

        mockMvc.perform(put("/avaliacoes/{id}", 99L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dtoAtualizado)))
                .andExpect(status().isNotFound());
    }

    /**
     * Testa o endpoint DELETE /avaliacoes/{id}.
     * Verifica se o serviço de exclusão é chamado e se o status é 204 No Content.
     */
    @Test
    @DisplayName("Deve deletar uma avaliação e retornar status 204 No Content")
    void deveDeletarAvaliacaoComSucesso() throws Exception {
        // Configura o mock para não fazer nada (void method)
        doNothing().when(service).deletar(1L);

        mockMvc.perform(delete("/avaliacoes/{id}", 1L))
                .andExpect(status().isNoContent());

        verify(service, times(1)).deletar(1L);
    }

    /**
     * Testa o cenário de erro no endpoint DELETE /avaliacoes/{id}.
     * Verifica se o tratamento de exceção retorna status 404 Not Found.
     */
    @Test
    @DisplayName("Deve retornar status 404 Not Found ao tentar deletar avaliação inexistente")
    void deveRetornar404AoDeletarAvaliacaoInexistente() throws Exception {
        // Simula a exceção de recurso não encontrado para o método void
        doThrow(new RecursoNaoEncontradoException("Avaliação não encontrada")).when(service).deletar(99L);

        mockMvc.perform(delete("/avaliacoes/{id}", 99L))
                .andExpect(status().isNotFound());
    }
}
