package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.EstabelecimentoDTO;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.usecase.EstabelecimentoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Classe de testes unitários de integração focada na camada de Controller (Web).
 *
 * <p>Utiliza a anotação {@code @WebMvcTest} para carregar apenas os componentes
 * necessários para o teste da camada MVC (Controladores, Filtros, Mappers, etc.),
 * isolando o componente {@link EstabelecimentoController}.</p>
 *
 * <p>O {@link EstabelecimentoService} é mockado ({@code @MockBean}) para garantir
 * que o teste se concentre apenas no comportamento do endpoint HTTP e na
 * serialização/desserialização de JSON, sem interagir com a lógica de negócio real.</p>
 */
@WebMvcTest(EstabelecimentoController.class)
@DisplayName("Testes para a classe EstabelecimentoController")
class EstabelecimentoControllerTest {

    /** Objeto MockMvc utilizado para simular requisições HTTP para o Controller. */
    private final MockMvc mockMvc;

    /** Objeto ObjectMapper utilizado para serializar e desserializar objetos JSON. */
    private final ObjectMapper objectMapper;

    /** Mock do serviço de domínio, injetado para controlar o comportamento dos casos de uso. */
    @MockBean
    private final EstabelecimentoService service;

    /** Objeto de dados (DTO) mockado para ser usado nos testes de requisição e resposta. */
    private final EstabelecimentoDTO estabelecimentoDTO = new EstabelecimentoDTO(
            1L, "Salão Estilosos", "Rua A", "Cidade B", "Estado C", "12345-678",
            LocalTime.of(9, 0), LocalTime.of(18, 0), Collections.emptyList());

    /**
     * Construtor para injeção de dependências automáticas pelo Spring Test.
     *
     * @param mockMvc O simulador de requisições HTTP.
     * @param objectMapper O utilitário para manipulação de JSON.
     * @param service O mock do serviço de estabelecimento.
     */
    @Autowired
    public EstabelecimentoControllerTest(MockMvc mockMvc, ObjectMapper objectMapper, EstabelecimentoService service) {
        this.mockMvc = mockMvc;
        this.objectMapper = objectMapper;
        this.service = service;
    }

    /**
     * Testa a criação de um novo estabelecimento via requisição POST para "/estabelecimentos".
     *
     * <p>Espera-se o código de status HTTP 201 (Created) e que o corpo da resposta
     * contenha o objeto {@link EstabelecimentoDTO} com o ID gerado.</p>
     *
     * @throws Exception se a requisição MockMvc falhar.
     */
    @Test
    @DisplayName("Deve criar um estabelecimento e retornar status 201")
    void deveCriarEstabelecimentoComSucesso() throws Exception {
        when(service.salvarEstabelecimento(any(EstabelecimentoDTO.class))).thenReturn(estabelecimentoDTO);

        mockMvc.perform(post("/estabelecimentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(estabelecimentoDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }

    /**
     * Testa a listagem de todos os estabelecimentos via requisição GET para "/estabelecimentos".
     *
     * <p>Espera-se o código de status HTTP 200 (OK) e que o corpo da resposta
     * seja uma lista contendo os estabelecimentos mockados.</p>
     *
     * @throws Exception se a requisição MockMvc falhar.
     */
    @Test
    @DisplayName("Deve listar todos os estabelecimentos e retornar status 200")
    void deveListarEstabelecimentosComSucesso() throws Exception {
        when(service.listarEstabelecimentos()).thenReturn(List.of(estabelecimentoDTO));

        mockMvc.perform(get("/estabelecimentos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Salão Estilosos"));
    }

    /**
     * Testa a busca de um estabelecimento por um ID existente via requisição GET para "/estabelecimentos/{id}".
     *
     * <p>Espera-se o código de status HTTP 200 (OK) e o objeto {@link EstabelecimentoDTO}
     * correspondente.</p>
     *
     * @throws Exception se a requisição MockMvc falhar.
     */
    @Test
    @DisplayName("Deve buscar um estabelecimento por ID e retornar status 200")
    void deveBuscarEstabelecimentoPorIdComSucesso() throws Exception {
        when(service.obterEstabelecimentoPorId(1L)).thenReturn(estabelecimentoDTO);

        mockMvc.perform(get("/estabelecimentos/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    /**
     * Testa o cenário de busca por um ID que não existe (ID 99L).
     *
     * <p>Espera-se que o serviço lance uma {@link RecursoNaoEncontradoException}
     * e que o Controller a intercepte, retornando o status HTTP 404 (Not Found).</p>
     *
     * @throws Exception se a requisição MockMvc falhar.
     */
    @Test
    @DisplayName("Deve retornar status 404 quando buscar um estabelecimento inexistente")
    void deveRetornar404QuandoEstabelecimentoNaoExiste() throws Exception {
        doThrow(new RecursoNaoEncontradoException("Estabelecimento não encontrado")).when(service).obterEstabelecimentoPorId(99L);

        mockMvc.perform(get("/estabelecimentos/{id}", 99L))
                .andExpect(status().isNotFound());
    }

    /**
     * Testa a atualização de um estabelecimento existente via requisição PUT para "/estabelecimentos/{id}".
     *
     * <p>Espera-se o código de status HTTP 200 (OK) e o objeto {@link EstabelecimentoDTO}
     * atualizado na resposta.</p>
     *
     * @throws Exception se a requisição MockMvc falhar.
     */
    @Test
    @DisplayName("Deve atualizar um estabelecimento e retornar status 200")
    void deveAtualizarEstabelecimentoComSucesso() throws Exception {
        when(service.atualizarEstabelecimento(eq(1L), any(EstabelecimentoDTO.class))).thenReturn(estabelecimentoDTO);

        mockMvc.perform(put("/estabelecimentos/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(estabelecimentoDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Salão Estilosos"));
    }

    /**
     * Testa a exclusão de um estabelecimento por ID via requisição DELETE para "/estabelecimentos/{id}".
     *
     * <p>Espera-se o código de status HTTP 204 (No Content), indicando
     * que a operação foi bem-sucedida e não há conteúdo a ser retornado.</p>
     *
     * @throws Exception se a requisição MockMvc falhar.
     */
    @Test
    @DisplayName("Deve deletar um estabelecimento e retornar status 204")
    void deveDeletarEstabelecimentoComSucesso() throws Exception {
        doNothing().when(service).deletarEstabelecimento(1L);

        mockMvc.perform(delete("/estabelecimentos/{id}", 1L))
                .andExpect(status().isNoContent());
    }
}
