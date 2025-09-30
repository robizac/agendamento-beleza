package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.ServicoDTO;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.usecase.ServicoService;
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
 * Classe de testes unitários para {@link ServicoController}.
 * <p>
 * Utiliza {@code @WebMvcTest} para focar apenas na camada de Controller (Web),
 * isolando-a das demais camadas de serviço e persistência.
 */
@WebMvcTest(ServicoController.class)
@DisplayName("Testes para a classe ServicoController")
class ServicoControllerTest {

    private final MockMvc mockMvc;
    private final ObjectMapper objectMapper;

    /** Mock da camada de serviço que o controller depende. */
    @MockBean
    private final ServicoService service;

    /** Objeto DTO base usado nos testes. */
    private ServicoDTO servicoDTO;

    /**
     * Construtor para injeção de dependências usadas nos testes (MockMvc, ObjectMapper, Service Mock).
     */
    @Autowired
    public ServicoControllerTest(MockMvc mockMvc, ObjectMapper objectMapper, ServicoService service) {
        this.mockMvc = mockMvc;
        this.objectMapper = objectMapper;
        this.service = service;
    }

    /**
     * Configuração inicial executada antes de cada método de teste.
     * Inicializa o DTO de serviço a ser usado como payload e retorno.
     */
    @BeforeEach
    void setUp() {
        this.servicoDTO = new ServicoDTO(1L, "Corte de Cabelo", "Um corte de cabelo simples.", 50.0, 1L);
    }

    /**
     * Testa o cenário de sucesso para a criação de um serviço (POST /servicos).
     * Deve retornar status HTTP 201 Created.
     */
    @Test
    @DisplayName("Deve cadastrar um novo serviço e retornar status 201 Created")
    void deveCadastrarServicoComSucesso() throws Exception {
        when(service.cadastrar(any(ServicoDTO.class))).thenReturn(servicoDTO);

        mockMvc.perform(post("/servicos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(servicoDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(servicoDTO.id()))
                .andExpect(jsonPath("$.nome").value(servicoDTO.nome()));
    }

    /**
     * Testa a listagem de todos os serviços (GET /servicos).
     * Deve retornar status HTTP 200 OK e o conteúdo esperado.
     */
    @Test
    @DisplayName("Deve listar todos os serviços e retornar status 200 OK")
    void deveListarTodosOsServicos() throws Exception {
        when(service.listarTodos()).thenReturn(List.of(servicoDTO));

        mockMvc.perform(get("/servicos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(servicoDTO.id()))
                .andExpect(jsonPath("$[0].nome").value(servicoDTO.nome()));
    }

    /**
     * Testa a busca de serviço por ID (GET /servicos/{id}) em caso de sucesso.
     * Deve retornar status HTTP 200 OK.
     */
    @Test
    @DisplayName("Deve buscar serviço por ID e retornar status 200 OK")
    void deveBuscarServicoPorIdComSucesso() throws Exception {
        when(service.buscarPorId(1L)).thenReturn(servicoDTO);

        mockMvc.perform(get("/servicos/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(servicoDTO.id()));
    }

    /**
     * Testa a busca de serviço por ID quando o recurso não existe.
     * Deve retornar status HTTP 404 Not Found.
     */
    @Test
    @DisplayName("Deve retornar status 404 Not Found ao buscar serviço inexistente")
    void deveRetornar404AoBuscarServicoInexistente() throws Exception {
        when(service.buscarPorId(99L)).thenThrow(new RecursoNaoEncontradoException("Serviço não encontrado"));

        mockMvc.perform(get("/servicos/{id}", 99L))
                .andExpect(status().isNotFound());
    }

    /**
     * Testa a atualização de um serviço existente (PUT /servicos/{id}) em caso de sucesso.
     * Deve retornar status HTTP 200 OK e os dados atualizados.
     */
    @Test
    @DisplayName("Deve atualizar um serviço e retornar status 200 OK")
    void deveAtualizarServicoComSucesso() throws Exception {
        ServicoDTO dtoAtualizado = new ServicoDTO(1L, "Corte e Barba", "Um corte de cabelo e barba.", 70.0, 1L);
        when(service.atualizar(eq(1L), any(ServicoDTO.class))).thenReturn(dtoAtualizado);

        mockMvc.perform(put("/servicos/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dtoAtualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value(dtoAtualizado.nome()));
    }

    /**
     * Testa a atualização de um serviço inexistente (PUT /servicos/{id}).
     * Deve retornar status HTTP 404 Not Found.
     */
    @Test
    @DisplayName("Deve retornar status 404 Not Found ao tentar atualizar serviço inexistente")
    void deveRetornar404AoAtualizarServicoInexistente() throws Exception {
        when(service.atualizar(eq(99L), any(ServicoDTO.class))).thenThrow(new RecursoNaoEncontradoException("Serviço não encontrado"));

        mockMvc.perform(put("/servicos/{id}", 99L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new ServicoDTO(99L, "Serviço Inexistente", "Descrição", 0.0, 1L))))
                .andExpect(status().isNotFound());
    }

    /**
     * Testa a exclusão de um serviço (DELETE /servicos/{id}) em caso de sucesso.
     * Deve retornar status HTTP 204 No Content.
     */
    @Test
    @DisplayName("Deve deletar um serviço e retornar status 204 No Content")
    void deveDeletarServicoComSucesso() throws Exception {
        doNothing().when(service).deletar(1L);

        mockMvc.perform(delete("/servicos/{id}", 1L))
                .andExpect(status().isNoContent());
    }

    /**
     * Testa a exclusão de um serviço inexistente (DELETE /servicos/{id}).
     * Deve retornar status HTTP 404 Not Found.
     */
    @Test
    @DisplayName("Deve retornar status 404 Not Found ao tentar deletar serviço inexistente")
    void deveRetornar404AoDeletarServicoInexistente() throws Exception {
        doThrow(new RecursoNaoEncontradoException("Serviço não encontrado")).when(service).deletar(99L);

        mockMvc.perform(delete("/servicos/{id}", 99L))
                .andExpect(status().isNotFound());
    }
}
