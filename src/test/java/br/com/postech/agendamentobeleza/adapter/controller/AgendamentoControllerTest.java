package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.AgendamentoDTO;
import br.com.postech.agendamentobeleza.domain.vo.StatusAgendamento;
import br.com.postech.agendamentobeleza.domain.usecase.AgendamentoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes unitários focados na camada de Controller (WebMvc) para {@link AgendamentoController}.
 *
 * <p>Utiliza a anotação {@code @WebMvcTest} para carregar apenas os componentes
 * relevantes para o Spring MVC, isolando o teste da lógica de serviço e persistência.</p>
 * <p>A injeção do {@link MockMvc} permite simular requisições HTTP para a API.</p>
 */
@WebMvcTest(AgendamentoController.class)
@DisplayName("Testes para a classe AgendamentoController")
class AgendamentoControllerTest {

    /** Objeto injetado para simular requisições HTTP para a camada de Controller. */
    private final MockMvc mockMvc;

    /** Objeto para serialização/desserialização de JSON, necessário para o corpo das requisições. */
    private final ObjectMapper objectMapper;

    /**
     * Mock da camada de serviço. Todas as chamadas de negócio são simuladas (stubbed).
     * O uso de {@code @MockBean} garante que o controller receba essa instância mockada.
     */
    @MockBean
    private AgendamentoService service;

    /** Objeto DTO padrão usado como entrada ou saída esperada nos testes. */
    private AgendamentoDTO agendamentoDTO;

    /**
     * Construtor que recebe as dependências injetadas pelo Spring Test.
     * @param mockMvc O simulador de chamadas HTTP.
     * @param objectMapper O utilitário para manipulação de JSON.
     */
    @Autowired
    public AgendamentoControllerTest(MockMvc mockMvc, ObjectMapper objectMapper) {
        this.mockMvc = mockMvc;
        this.objectMapper = objectMapper;
    }

    /**
     * Configuração inicial executada antes de cada teste.
     *
     * <p>Inicializa o {@link AgendamentoDTO} de teste e registra o {@code JavaTimeModule}
     * no {@link ObjectMapper} para garantir a correta manipulação de {@link LocalDateTime}
     * nas chamadas de serialização JSON.</p>
     */
    @BeforeEach
    void setUp() {
        // Registra o módulo para serializar e desserializar objetos de data e hora
        objectMapper.registerModule(new JavaTimeModule());
        this.agendamentoDTO = new AgendamentoDTO(
                1L, LocalDateTime.now().plusDays(1), StatusAgendamento.PENDENTE, 1L, 1L, 1L
        );
    }

    /**
     * Testa o endpoint POST /agendamentos.
     * Deve simular o agendamento com sucesso na camada de serviço e retornar o status HTTP 201 (Created).
     * @throws Exception se a chamada MockMvc falhar.
     */
    @Test
    @DisplayName("Deve agendar um novo serviço e retornar status 201 Created")
    void deveAgendarComSucesso() throws Exception {
        when(service.agendar(any(AgendamentoDTO.class))).thenReturn(agendamentoDTO);

        mockMvc.perform(post("/agendamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(agendamentoDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }

    /**
     * Testa o endpoint POST /agendamentos com dados que levariam a uma exceção no serviço.
     * Deve retornar o status HTTP 400 (Bad Request).
     * @throws Exception se a chamada MockMvc falhar.
     */
    @Test
    @DisplayName("Deve retornar status 400 Bad Request ao agendar com dados inválidos")
    void deveRetornar400AoAgendarComDadosInvalidos() throws Exception {
        when(service.agendar(any(AgendamentoDTO.class))).thenThrow(new IllegalArgumentException("Dados inválidos"));

        mockMvc.perform(post("/agendamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(agendamentoDTO)))
                .andExpect(status().isBadRequest());
    }

    /**
     * Testa o endpoint GET /agendamentos.
     * Deve retornar uma lista de agendamentos e o status HTTP 200 (OK).
     * @throws Exception se a chamada MockMvc falhar.
     */
    @Test
    @DisplayName("Deve listar todos os agendamentos e retornar status 200 OK")
    void deveListarTodosOsAgendamentos() throws Exception {
        when(service.listarTodos()).thenReturn(List.of(agendamentoDTO));

        mockMvc.perform(get("/agendamentos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L));
    }

    /**
     * Testa o endpoint GET /agendamentos/{id} para um ID existente.
     * Deve retornar o agendamento encontrado e o status HTTP 200 (OK).
     * @throws Exception se a chamada MockMvc falhar.
     */
    @Test
    @DisplayName("Deve buscar um agendamento por ID e retornar status 200 OK")
    void deveBuscarPorIdComSucesso() throws Exception {
        when(service.buscarPorId(1L)).thenReturn(agendamentoDTO);

        mockMvc.perform(get("/agendamentos/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    /**
     * Testa o endpoint GET /agendamentos/{id} para um ID inexistente.
     * O serviço deve lançar {@link NoSuchElementException}, e o Controller deve mapear para o status HTTP 404 (Not Found).
     * @throws Exception se a chamada MockMvc falhar.
     */
    @Test
    @DisplayName("Deve retornar status 404 Not Found quando buscar um agendamento inexistente")
    void deveRetornar404QuandoAgendamentoNaoExiste() throws Exception {
        when(service.buscarPorId(99L)).thenThrow(new NoSuchElementException("Agendamento não encontrado"));

        mockMvc.perform(get("/agendamentos/{id}", 99L))
                .andExpect(status().isNotFound());
    }

    /**
     * Testa o endpoint PATCH /agendamentos/{id}/reagendar.
     * Deve simular o reagendamento com sucesso e retornar o status HTTP 200 (OK) com o DTO atualizado.
     * @throws Exception se a chamada MockMvc falhar.
     */
    @Test
    @DisplayName("Deve reagendar um agendamento e retornar status 200 OK")
    void deveReagendarAgendamentoComSucesso() throws Exception {
        LocalDateTime novaData = LocalDateTime.now().plusDays(2);
        AgendamentoDTO dtoAtualizado = new AgendamentoDTO(
                1L, novaData, StatusAgendamento.CONFIRMADO, 1L, 1L, 1L
        );

        when(service.reagendar(eq(1L), any(LocalDateTime.class))).thenReturn(dtoAtualizado);

        mockMvc.perform(patch("/agendamentos/{id}/reagendar", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(novaData)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.dataHora").value(dtoAtualizado.dataHora().toString()));
    }

    /**
     * Testa o endpoint PATCH /agendamentos/{id}/reagendar para um ID inexistente.
     * Deve retornar o status HTTP 404 (Not Found).
     * @throws Exception se a chamada MockMvc falhar.
     */
    @Test
    @DisplayName("Deve retornar status 404 Not Found quando reagendar um agendamento inexistente")
    void deveRetornar404QuandoReagendarAgendamentoNaoExiste() throws Exception {
        LocalDateTime novaData = LocalDateTime.now().plusDays(2);
        when(service.reagendar(eq(99L), any(LocalDateTime.class))).thenThrow(new NoSuchElementException("Agendamento não encontrado"));

        mockMvc.perform(patch("/agendamentos/{id}/reagendar", 99L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(novaData)))
                .andExpect(status().isNotFound());
    }

    /**
     * Testa o endpoint DELETE /agendamentos/{id}.
     * Deve simular o cancelamento com sucesso e retornar o status HTTP 204 (No Content).
     * @throws Exception se a chamada MockMvc falhar.
     */
    @Test
    @DisplayName("Deve cancelar um agendamento e retornar status 204 No Content")
    void deveCancelarAgendamentoComSucesso() throws Exception {
        mockMvc.perform(delete("/agendamentos/{id}", 1L))
                .andExpect(status().isNoContent());
    }

    /**
     * Testa o endpoint DELETE /agendamentos/{id} para um ID inexistente.
     * Deve retornar o status HTTP 404 (Not Found).
     * @throws Exception se a chamada MockMvc falhar.
     */
    @Test
    @DisplayName("Deve retornar status 404 Not Found quando tentar cancelar agendamento inexistente")
    void deveRetornar404AoTentarCancelarAgendamentoInexistente() throws Exception {
        doThrow(new NoSuchElementException("Agendamento não encontrado")).when(service).cancelar(99L);

        mockMvc.perform(delete("/agendamentos/{id}", 99L))
                .andExpect(status().isNotFound());
    }
}
