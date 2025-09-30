package br.com.postech.agendamentobeleza.adapter.controller;

// Imports do Swagger (OpenAPI)
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import br.com.postech.agendamentobeleza.adapter.dto.ServicoDTO;
import br.com.postech.agendamentobeleza.domain.usecase.ServicoService;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST responsável por expor os endpoints para gerenciamento de Serviços
 * oferecidos em um estabelecimento de beleza.
 *
 * <p>Utiliza o padrão RESTful para as operações CRUD (Create, Read, Update, Delete)
 * e lida com a serialização/desserialização de objetos {@link ServicoDTO}.</p>
 */
@RestController
@RequestMapping("/servicos")
@RequiredArgsConstructor
@Tag(name = "Serviços", description = "Endpoints para gerenciamento de serviços de beleza oferecidos.")
public class ServicoController {

    /**
     * Injeção de dependência do serviço de domínio para manipulação da lógica de negócio.
     */
    private final ServicoService service;

    /**
     * Cadastra um novo serviço.
     *
     * @param dto O DTO contendo os dados do novo serviço a ser cadastrado.
     * @return {@code ResponseEntity} contendo o DTO do serviço cadastrado e status HTTP 201 (Created).
     */
    @Operation(summary = "Cadastra um novo serviço", description = "Cria um novo serviço no sistema de agendamento.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Serviço cadastrado com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ServicoDTO.class))),
                    @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos.")
            })
    @PostMapping
    public ResponseEntity<ServicoDTO> cadastrar(@RequestBody ServicoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(dto));
    }

    /**
     * Lista todos os serviços cadastrados.
     *
     * @return {@code ResponseEntity} contendo uma lista de {@code ServicoDTO} e status HTTP 200 (OK).
     */
    @Operation(summary = "Lista todos os serviços", description = "Retorna uma lista de todos os serviços de beleza disponíveis.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de serviços retornada com sucesso.",
                            content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ServicoDTO.class)))),
                    @ApiResponse(responseCode = "204", description = "Nenhum serviço encontrado (Lista vazia).")
            })
    @GetMapping
    public ResponseEntity<List<ServicoDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    /**
     * Busca um serviço específico pelo seu identificador único.
     *
     * <p>Em caso de sucesso, retorna status HTTP 200 (OK). Se o recurso não for encontrado,
     * captura a exceção {@link RecursoNaoEncontradoException} e retorna status HTTP 404 (Not Found).</p>
     *
     * @param id O ID do serviço a ser buscado.
     * @return {@code ResponseEntity} contendo o DTO do serviço ou status 404.
     */
    @Operation(summary = "Busca serviço por ID", description = "Retorna um serviço específico dado seu ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Serviço encontrado com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ServicoDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Serviço não encontrado para o ID especificado.")
            })
    @GetMapping("/{id}")
    public ResponseEntity<ServicoDTO> buscar(
            @Parameter(description = "ID do serviço a ser buscado", required = true)
            @PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.buscarPorId(id));
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Atualiza os dados de um serviço existente.
     *
     * <p>Em caso de sucesso, retorna status HTTP 200 (OK) com o DTO atualizado. Se o recurso não existir,
     * retorna status HTTP 404 (Not Found).</p>
     *
     * @param id O ID do serviço a ser atualizado.
     * @param dto O DTO com os novos dados do serviço.
     * @return {@code ResponseEntity} contendo o DTO atualizado ou status 404.
     */
    @Operation(summary = "Atualiza serviço por ID", description = "Atualiza completamente os dados de um serviço existente.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Serviço atualizado com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ServicoDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Serviço não encontrado para o ID especificado."),
                    @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos.")
            })
    @PutMapping("/{id}")
    public ResponseEntity<ServicoDTO> atualizar(
            @Parameter(description = "ID do serviço a ser atualizado", required = true)
            @PathVariable Long id,
            @RequestBody ServicoDTO dto) {
        try {
            return ResponseEntity.ok(service.atualizar(id, dto));
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Deleta um serviço pelo seu identificador.
     *
     * <p>Em caso de sucesso, retorna status HTTP 204 (No Content). Se o recurso não for encontrado,
     * retorna status HTTP 404 (Not Found).</p>
     *
     * @param id O ID do serviço a ser deletado.
     * @return {@code ResponseEntity} sem corpo e status 204 ou 404.
     */
    @Operation(summary = "Deleta serviço por ID", description = "Exclui um serviço específico dado seu ID.",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Serviço deletado com sucesso."),
                    @ApiResponse(responseCode = "404", description = "Serviço não encontrado para o ID especificado.")
            })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do serviço a ser deletado", required = true)
            @PathVariable Long id) {
        try {
            service.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
