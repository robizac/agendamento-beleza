package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.ClienteCreationDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ClienteDTO;
import br.com.postech.agendamentobeleza.domain.usecase.ClienteService;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
// Imports do Swagger (OpenAPI)
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
// Imports do Spring e Lombok
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gerenciamento de clientes.
 * Define os endpoints para operações CRUD (Criação, Leitura, Atualização, Exclusão) de clientes.
 * <p>
 * A anotação {@code @RequiredArgsConstructor} é usada pelo Lombok para gerar um construtor
 * com todos os campos finais, facilitando a Injeção de Dependência do {@code ClienteService}.
 */
@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
@Validated
@Tag(name = "Clientes", description = "Operações de gerenciamento de clientes.") // Anotação de Tag no nível da classe
public class ClienteController {

    private final ClienteService clienteService;

    /**
     * Cria um novo cliente.
     * <p>
     * Utiliza o DTO de criação ({@code ClienteCreationDTO}) que tipicamente omite o ID,
     * permitindo que o sistema o gere automaticamente.
     *
     * @param dto DTO contendo os dados do cliente a ser criado.
     * @return ResponseEntity contendo o {@code ClienteDTO} criado com o ID e status HTTP 201 (Created).
     */
    @PostMapping
    @Operation(summary = "Cria um novo cliente",
            description = "Registra um novo cliente no sistema. O ID é gerado automaticamente.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Cliente criado com sucesso",
                            content = @Content(schema = @Schema(implementation = ClienteDTO.class))),
                    @ApiResponse(responseCode = "400", description = "Dados de requisição inválidos")
            })
    public ResponseEntity<ClienteDTO> criarCliente(@RequestBody ClienteCreationDTO dto) {
        ClienteDTO novoCliente = clienteService.criarCliente(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoCliente);
    }

    /**
     * Lista todos os clientes cadastrados no sistema.
     *
     * @return ResponseEntity contendo uma lista de {@code ClienteDTO} e status HTTP 200 (OK).
     */
    @GetMapping
    @Operation(summary = "Lista todos os clientes",
            description = "Retorna uma lista de todos os clientes cadastrados.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de clientes retornada",
                            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ClienteDTO.class))))
            })
    public ResponseEntity<List<ClienteDTO>> listarClientes() {
        List<ClienteDTO> clientes = clienteService.listarClientes();
        return ResponseEntity.ok(clientes);
    }

    /**
     * Obtém os detalhes de um cliente específico pelo seu ID.
     *
     * @param id O ID do cliente a ser buscado.
     * @return ResponseEntity contendo o {@code ClienteDTO} se encontrado e status HTTP 200 (OK).
     * @throws RecursoNaoEncontradoException Se o cliente com o ID fornecido não for encontrado,
     * retorna um status HTTP 404 (Not Found).
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtém cliente por ID",
            description = "Retorna os detalhes de um cliente específico.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Cliente encontrado com sucesso",
                            content = @Content(schema = @Schema(implementation = ClienteDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
            })
    public ResponseEntity<ClienteDTO> obterClientePorId(
            @Parameter(description = "ID do cliente a ser buscado", example = "1")
            @PathVariable Long id) {
        try {
            ClienteDTO dto = clienteService.obterClientePorId(id);
            return ResponseEntity.ok(dto);
        } catch (RecursoNaoEncontradoException e) {
            // Retorna 404 Not Found se o recurso não for encontrado
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Atualiza os dados de um cliente existente.
     * <p>
     * O ID é fornecido como variável de caminho ({@code @PathVariable}), e o corpo da requisição
     * ({@code @RequestBody}) contém os novos dados do cliente.
     *
     * @param id O ID do cliente a ser atualizado.
     * @param dto DTO contendo os dados de atualização do cliente.
     * @return ResponseEntity contendo o {@code ClienteDTO} atualizado e status HTTP 200 (OK).
     * @throws RecursoNaoEncontradoException Se o cliente com o ID fornecido não for encontrado,
     * retorna um status HTTP 404 (Not Found).
     */
    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um cliente por ID",
            description = "Substitui os dados de um cliente existente com o DTO fornecido.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Cliente atualizado com sucesso",
                            content = @Content(schema = @Schema(implementation = ClienteDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
            })
    public ResponseEntity<ClienteDTO> atualizarCliente(
            @Parameter(description = "ID do cliente a ser atualizado", example = "1")
            @PathVariable Long id, @RequestBody ClienteDTO dto) {
        try {
            ClienteDTO clienteAtualizado = clienteService.atualizarCliente(id, dto);
            return ResponseEntity.ok(clienteAtualizado);
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Deleta um cliente do sistema pelo seu ID.
     *
     * @param id O ID do cliente a ser deletado.
     * @return ResponseEntity com status HTTP 204 (No Content) se a exclusão for bem-sucedida.
     * @throws RecursoNaoEncontradoException Se o cliente com o ID fornecido não for encontrado,
     * retorna um status HTTP 404 (Not Found).
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta um cliente por ID",
            description = "Remove o cliente permanentemente do sistema.",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Cliente deletado com sucesso"),
                    @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
            })
    public ResponseEntity<Void> deletarCliente(
            @Parameter(description = "ID do cliente a ser deletado", example = "1")
            @PathVariable Long id) {
        try {
            clienteService.deletarCliente(id);
            return ResponseEntity.noContent().build();
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
