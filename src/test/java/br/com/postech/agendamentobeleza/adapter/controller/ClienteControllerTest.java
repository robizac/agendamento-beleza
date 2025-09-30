package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.ClienteCreationDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ClienteDTO;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.usecase.ClienteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Classe de testes de integração da camada Web/MVC para o {@code ClienteController}.
 * <p>
 * Utiliza a anotação {@code @WebMvcTest} para focar apenas na camada de Controller,
 * isolando o teste do restante da lógica de negócio e infraestrutura. O {@code ClienteService}
 * é simulado (mocked) para garantir que apenas o comportamento do controlador
 * e o mapeamento HTTP estejam sendo testados.
 */
@WebMvcTest(ClienteController.class)
@DisplayName("Testes para a classe ClienteController")
class ClienteControllerTest {

    private final MockMvc mockMvc;
    private final ObjectMapper objectMapper;

    /**
     * Serviço de cliente simulado (mocked) para isolar o teste do Controller.
     * O Spring Boot injeta um Mockito Mock no lugar da implementação real.
     */
    @MockBean
    private final ClienteService clienteService;

    /**
     * Construtor para injeção de dependência automática dos componentes de teste.
     *
     * @param mockMvc O principal objeto para simular requisições HTTP e verificar respostas.
     * @param objectMapper O objeto para serialização e desserialização de JSON.
     * @param clienteService O serviço simulado (mock) injetado para uso nos testes.
     */
    @Autowired
    public ClienteControllerTest(MockMvc mockMvc, ObjectMapper objectMapper, ClienteService clienteService) {
        this.mockMvc = mockMvc;
        this.objectMapper = objectMapper;
        this.clienteService = clienteService;
    }

    @Test
    @DisplayName("Deve criar um cliente e retornar status 201 Created")
    void deveCriarClienteComSucesso() throws Exception {
        // Cenário
        ClienteCreationDTO clienteDTO = new ClienteCreationDTO("João", "joao@email.com", "(11) 98765-4321");
        ClienteDTO clienteSalvoDTO = new ClienteDTO(1L, "João", "joao@email.com", "(11) 98765-4321");
        // Simula o comportamento: quando o service.criarCliente for chamado, retorne o cliente salvo.
        when(clienteService.criarCliente(any(ClienteCreationDTO.class))).thenReturn(clienteSalvoDTO);

        // Ação e Verificação
        mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(clienteDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nome").value("João"))
                .andExpect(jsonPath("$.email").value("joao@email.com"));
    }

    @Test
    @DisplayName("Deve listar todos os clientes e retornar status 200 Ok")
    void deveListarTodosClientesComSucesso() throws Exception {
        // Cenário
        List<ClienteDTO> clientes = List.of(
                new ClienteDTO(1L, "Ana", "ana@email.com", "(11) 98765-4321"),
                new ClienteDTO(2L, "Pedro", "pedro@email.com", "(11) 98765-4321")
        );
        // Simula o comportamento: quando o service.listarClientes for chamado, retorne a lista.
        when(clienteService.listarClientes()).thenReturn(clientes);

        // Ação e Verificação
        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nome").value("Ana"))
                .andExpect(jsonPath("$[1].nome").value("Pedro"));
    }

    @Test
    @DisplayName("Deve buscar um cliente por ID e retornar status 200 Ok")
    void deveBuscarClientePorIdComSucesso() throws Exception {
        // Cenário
        Long id = 1L;
        ClienteDTO clienteDTO = new ClienteDTO(id, "Ana", "ana@email.com", "(11) 98765-4321");
        // Simula o comportamento: quando o service.obterClienteDTOPorId for chamado, retorne o cliente.
        when(clienteService.obterClientePorId(id)).thenReturn(clienteDTO);

        // Ação e Verificação
        mockMvc.perform(get("/clientes/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.nome").value("Ana"));
    }

    @Test
    @DisplayName("Deve retornar status 404 Not Found quando o cliente não existir")
    void deveRetornar404QuandoClienteNaoExiste() throws Exception {
        // Cenário
        Long id = 99L;
        // Simula o comportamento: quando o service.obterClienteDTOPorId for chamado com ID inexistente, lance a exceção.
        when(clienteService.obterClientePorId(id)).thenThrow(new RecursoNaoEncontradoException("Cliente não encontrado"));

        // Ação e Verificação
        mockMvc.perform(get("/clientes/{id}", id))
                .andExpect(status().isNotFound()); // Verifica se o Controller mapeou a exceção para 404
    }

    @Test
    @DisplayName("Deve atualizar um cliente e retornar status 200 Ok")
    void deveAtualizarClienteComSucesso() throws Exception {
        // Cenário
        Long id = 1L;
        ClienteDTO clienteDTO = new ClienteDTO(id, "Ana Atualizada", "ana@email.com", "(11) 98765-4321");
        // Simula o comportamento: quando o service.atualizarCliente for chamado, retorne o DTO atualizado.
        when(clienteService.atualizarCliente(eq(id), any(ClienteDTO.class))).thenReturn(clienteDTO);

        // Ação e Verificação
        mockMvc.perform(put("/clientes/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(clienteDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ana Atualizada"));
    }

    @Test
    @DisplayName("Deve deletar um cliente e retornar status 204 No Content")
    void deveDeletarClienteComSucesso() throws Exception {
        // Cenário
        Long id = 1L;
        // Simula o comportamento: quando o service.deletarCliente for chamado, não faça nada (void method).
        doNothing().when(clienteService).deletarCliente(id);

        // Ação e Verificação
        mockMvc.perform(delete("/clientes/{id}", id))
                .andExpect(status().isNoContent()); // Verifica o status 204 para sucesso em deleção.

        // Verifica se o método do serviço foi realmente chamado UMA vez.
        verify(clienteService, times(1)).deletarCliente(id);
    }
}
