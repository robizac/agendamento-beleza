package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.EstabelecimentoDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ProfissionalDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ServicoDTO;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.usecase.ProfissionalService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes unitários para a camada de controle REST (Controller) de Profissional.
 * <p>
 * Utiliza {@link MockMvc} para simular requisições HTTP e valida se as chamadas
 * para a camada de serviço ({@link ProfissionalService}) estão corretas e se os
 * status HTTP de retorno correspondem ao esperado.
 */
@ExtendWith(MockitoExtension.class)
public class ProfissionalControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ProfissionalService profissionalService;

    @InjectMocks
    private ProfissionalController profissionalController;

    private ObjectMapper objectMapper;

    private EstabelecimentoDTO estabelecimentoDTO;

    /**
     * Configuração inicial executada antes de cada teste.
     * 1. Inicializa o {@link MockMvc} para o controller.
     * 2. Configura o {@link ObjectMapper} para serialização JSON (incluindo suporte a Java Time).
     * 3. Cria um DTO de Estabelecimento para ser reutilizado nos testes de Profissional.
     */
    @BeforeEach
    public void setup() {
        // Inicializa o MockMvc
        mockMvc = MockMvcBuilders.standaloneSetup(profissionalController).build();

        // Inicializa e configura o ObjectMapper para suportar tipos de data/hora do Java 8
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        estabelecimentoDTO = new EstabelecimentoDTO(
                1L,
                "Estabelecimento Exemplo",
                "Rua Exemplo, 123",
                "São Paulo",
                "SP",
                "12345-678",
                LocalTime.of(8, 0),
                LocalTime.of(18, 0),
                Collections.emptyList()
        );
    }

    /**
     * Testa o cenário de criação de um novo profissional com sucesso.
     * Deve retornar status HTTP 201 Created.
     */
    @Test
    void shouldCreateProfissionalSuccessfully() throws Exception {
        var servicoDTO = new ServicoDTO(null, "Corte de cabelo", "Corte unissex", 50.0, null);
        var profissionalDTO = new ProfissionalDTO(null, "João Silva", estabelecimentoDTO, Collections.singletonList(servicoDTO));
        var profissionalCriado = new ProfissionalDTO(1L, "João Silva", estabelecimentoDTO, Collections.singletonList(servicoDTO));

        when(profissionalService.cadastrar(any(ProfissionalDTO.class))).thenReturn(profissionalCriado);

        mockMvc.perform(post("/profissionais")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(profissionalDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("João Silva"));

        verify(profissionalService, times(1)).cadastrar(any(ProfissionalDTO.class));
    }

    /**
     * Testa o cenário de atualização de um profissional existente com sucesso.
     * Deve retornar status HTTP 200 OK.
     */
    @Test
    void shouldUpdateProfissionalSuccessfully() throws Exception {
        Long profissionalId = 1L;
        var servicoDTO = new ServicoDTO(1L, "Corte de cabelo", "Corte unissex", 50.0, profissionalId);
        var profissionalDTO = new ProfissionalDTO(profissionalId, "João Silva Atualizado", estabelecimentoDTO, Collections.singletonList(servicoDTO));

        when(profissionalService.atualizar(eq(profissionalId), any(ProfissionalDTO.class))).thenReturn(profissionalDTO);

        mockMvc.perform(put("/profissionais/{id}", profissionalId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(profissionalDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("João Silva Atualizado"));

        verify(profissionalService, times(1)).atualizar(eq(profissionalId), any(ProfissionalDTO.class));
    }

    /**
     * Testa o cenário de falha ao tentar atualizar um profissional que não existe.
     * Deve lançar {@link RecursoNaoEncontradoException} e retornar status HTTP 404 Not Found.
     */
    @Test
    void shouldReturnNotFoundWhenUpdatingNonExistentProfissional() throws Exception {
        Long profissionalId = 99L;
        var profissionalDTO = new ProfissionalDTO(profissionalId, "Não Existe", estabelecimentoDTO, Collections.emptyList());

        when(profissionalService.atualizar(eq(profissionalId), any(ProfissionalDTO.class)))
                .thenThrow(new RecursoNaoEncontradoException("Profissional não encontrado"));

        mockMvc.perform(put("/profissionais/{id}", profissionalId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(profissionalDTO)))
                .andExpect(status().isNotFound());

        verify(profissionalService, times(1)).atualizar(eq(profissionalId), any(ProfissionalDTO.class));
    }

    /**
     * Testa a busca de um profissional por ID com sucesso.
     * Deve retornar status HTTP 200 OK.
     */
    @Test
    void shouldFindProfissionalByIdSuccessfully() throws Exception {
        Long profissionalId = 1L;
        var profissionalDTO = new ProfissionalDTO(profissionalId, "João Silva", estabelecimentoDTO, List.of(new ServicoDTO(1L, "Corte", "Corte unissex", 50.0, profissionalId)));

        when(profissionalService.buscarPorId(profissionalId)).thenReturn(profissionalDTO);

        mockMvc.perform(get("/profissionais/{id}", profissionalId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("João Silva"));

        verify(profissionalService, times(1)).buscarPorId(profissionalId);
    }

    /**
     * Testa o cenário de falha ao tentar buscar um profissional que não existe.
     * Deve lançar {@link RecursoNaoEncontradoException} e retornar status HTTP 404 Not Found.
     */
    @Test
    void shouldReturnNotFoundWhenFindingNonExistentProfissionalById() throws Exception {
        Long profissionalId = 99L;

        when(profissionalService.buscarPorId(profissionalId))
                .thenThrow(new RecursoNaoEncontradoException("Profissional não encontrado com o ID: " + profissionalId));

        mockMvc.perform(get("/profissionais/{id}", profissionalId))
                .andExpect(status().isNotFound());

        verify(profissionalService, times(1)).buscarPorId(profissionalId);
    }

    /**
     * Testa a listagem de todos os profissionais.
     * Deve retornar status HTTP 200 OK e uma lista com todos os profissionais cadastrados.
     */
    @Test
    void shouldListAllProfissionaisSuccessfully() throws Exception {
        var profissional1 = new ProfissionalDTO(1L, "João Silva", estabelecimentoDTO, Collections.emptyList());
        var profissional2 = new ProfissionalDTO(2L, "Maria Souza", estabelecimentoDTO, Collections.emptyList());
        List<ProfissionalDTO> profissionais = List.of(profissional1, profissional2);

        when(profissionalService.listarTodos()).thenReturn(profissionais);

        mockMvc.perform(get("/profissionais"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nome").value("João Silva"))
                .andExpect(jsonPath("$[1].nome").value("Maria Souza"));

        verify(profissionalService, times(1)).listarTodos();
    }

    /**
     * Testa a exclusão de um profissional por ID com sucesso.
     * Deve retornar status HTTP 204 No Content.
     */
    @Test
    void shouldDeleteProfissionalSuccessfully() throws Exception {
        Long profissionalId = 1L;

        doNothing().when(profissionalService).deletar(profissionalId);

        mockMvc.perform(delete("/profissionais/{id}", profissionalId))
                .andExpect(status().isNoContent());

        verify(profissionalService, times(1)).deletar(profissionalId);
    }

    /**
     * Testa o cenário de falha ao tentar excluir um profissional que não existe.
     * Deve lançar {@link RecursoNaoEncontradoException} e retornar status HTTP 404 Not Found.
     */
    @Test
    void shouldReturnNotFoundWhenDeletingNonExistentProfissional() throws Exception {
        Long profissionalId = 99L;

        doThrow(new RecursoNaoEncontradoException("Profissional não encontrado"))
                .when(profissionalService).deletar(profissionalId);

        mockMvc.perform(delete("/profissionais/{id}", profissionalId))
                .andExpect(status().isNotFound());

        verify(profissionalService, times(1)).deletar(profissionalId);
    }
}
