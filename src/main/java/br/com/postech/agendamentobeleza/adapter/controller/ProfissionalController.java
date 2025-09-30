package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.ProfissionalDTO;
import br.com.postech.agendamentobeleza.domain.usecase.ProfissionalService;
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
 * Controlador REST para gerenciamento de Profissionais.
 * <p>
 * Expõe endpoints para operações CRUD de profissionais, atuando como o ponto
 * de entrada da camada de adaptadores (Driven Adapter) para o mundo externo.
 * Garante que a comunicação com o serviço de domínio {@link ProfissionalService}
 * seja feita e trata exceções de recursos não encontrados, traduzindo-as
 * para os códigos de status HTTP apropriados.
 */
@RestController
@RequestMapping("/profissionais")
@RequiredArgsConstructor
@Validated
@Tag(name = "Profissionais", description = "Endpoints para gerenciamento de profissionais de beleza")
public class ProfissionalController {

    private final ProfissionalService service;

    /**
     * Cadastra um novo profissional.
     */
    @Operation(
            summary = "Cadastrar um novo profissional",
            description = "Cria um novo profissional no sistema",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Profissional cadastrado com sucesso",
                            content = @Content(schema = @Schema(implementation = ProfissionalDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Requisição inválida (dados incompletos ou mal formatados)"
                    )
            }
    )
    @PostMapping
    public ResponseEntity<ProfissionalDTO> cadastrar(@RequestBody ProfissionalDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(dto));
    }

    /**
     * Lista todos os profissionais existentes.
     */
    @Operation(
            summary = "Listar todos os profissionais",
            description = "Retorna uma lista de todos os profissionais cadastrados",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Lista de profissionais retornada com sucesso",
                            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProfissionalDTO.class)))
                    )
            }
    )
    @GetMapping
    public ResponseEntity<List<ProfissionalDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    /**
     * Busca um profissional pelo seu ID.
     */
    @Operation(
            summary = "Buscar profissional por ID",
            description = "Busca e retorna um profissional específico pelo seu ID",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Profissional encontrado com sucesso",
                            content = @Content(schema = @Schema(implementation = ProfissionalDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Profissional não encontrado"
                    )
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<ProfissionalDTO> buscar(
            @Parameter(description = "ID do profissional", example = "1")
            @PathVariable Long id
    ) {
        try {
            return ResponseEntity.ok(service.buscarPorId(id));
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Atualiza os dados de um profissional existente.
     */
    @Operation(
            summary = "Atualizar profissional",
            description = "Atualiza os dados de um profissional existente pelo ID",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Profissional atualizado com sucesso",
                            content = @Content(schema = @Schema(implementation = ProfissionalDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Profissional não encontrado"
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Requisição inválida"
                    )
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<ProfissionalDTO> atualizar(
            @Parameter(description = "ID do profissional a ser atualizado", example = "1")
            @PathVariable Long id,
            @RequestBody ProfissionalDTO dto
    ) {
        try {
            return ResponseEntity.ok(service.atualizar(id, dto));
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Deleta um profissional pelo seu ID.
     */
    @Operation(
            summary = "Deletar profissional",
            description = "Remove um profissional do sistema pelo ID",
            responses = {
                    @ApiResponse(
                            responseCode = "204",
                            description = "Profissional deletado com sucesso (No Content)"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Profissional não encontrado"
                    )
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do profissional a ser deletado", example = "1")
            @PathVariable Long id
    ) {
        try {
            service.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
