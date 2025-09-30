package br.com.postech.agendamentobeleza.adapter.controller;

// Imports do Swagger (OpenAPI)
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import br.com.postech.agendamentobeleza.adapter.dto.AvaliacaoDTO;
import br.com.postech.agendamentobeleza.domain.usecase.AvaliacaoService;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;

// Imports do Spring e Lombok
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * Controlador REST para gerenciar operações relacionadas a Avaliações de serviços e profissionais.
 * <p>
 * Define os endpoints para criar, listar, buscar, atualizar e deletar avaliações.
 * </p>
 */
@RestController
@RequestMapping("/avaliacoes")
@RequiredArgsConstructor
@Validated
@Tag(name = "Avaliações", description = "Endpoints para gerenciamento de avaliações de serviços e profissionais.")
public class AvaliacaoController {

    private final AvaliacaoService service;

    /**
     * Cria uma nova avaliação no sistema.
     *
     * @param dto O DTO contendo os dados da nova avaliação.
     * @return ResponseEntity com a AvaliacaoDTO criada e status HTTP 201 (Created).
     */
    @PostMapping
    @Operation(summary = "Cria uma nova avaliação",
            description = "Registra uma nova avaliação de um cliente para um serviço/profissional.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Avaliação criada com sucesso",
                            // CORREÇÃO: mediaType movido para dentro de @Content
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = AvaliacaoDTO.class))),
                    @ApiResponse(responseCode = "400", description = "Requisição inválida (dados incompletos ou incorretos)")
            })
    public ResponseEntity<AvaliacaoDTO> criarAvaliacao(@RequestBody AvaliacaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criarAvaliacao(dto));
    }

    /**
     * Lista avaliações por um ID de estabelecimento específico.
     *
     * @param estabelecimentoId O ID do estabelecimento para filtrar as avaliações.
     * @return ResponseEntity com a lista de AvaliacaoDTOs e status HTTP 200 (OK).
     */
    @GetMapping(params = "estabelecimentoId")
    @Operation(summary = "Lista avaliações por estabelecimento",
            description = "Retorna uma lista de todas as avaliações associadas a um estabelecimento específico.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de avaliações retornada com sucesso",
                            // CORREÇÃO: mediaType movido para dentro de @Content
                            content = @Content(mediaType = "application/json",
                                    array = @ArraySchema(schema = @Schema(implementation = AvaliacaoDTO.class)))),
                    @ApiResponse(responseCode = "404", description = "Estabelecimento não encontrado ou sem avaliações")
            })
    public ResponseEntity<List<AvaliacaoDTO>> listarPorEstabelecimento(
            @Parameter(description = "ID do estabelecimento para filtragem") @RequestParam Long estabelecimentoId) {
        return ResponseEntity.ok(service.listarPorEstabelecimento(estabelecimentoId));
    }

    /**
     * Busca uma avaliação específica pelo seu ID.
     *
     * @param id O ID da avaliação a ser buscada.
     * @return ResponseEntity com a AvaliacaoDTO encontrada e status HTTP 200 (OK), ou 404 (Not Found).
     */
    @GetMapping("/{id}")
    @Operation(summary = "Busca uma avaliação por ID",
            description = "Retorna os detalhes de uma avaliação específica.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Avaliação encontrada com sucesso",
                            // CORREÇÃO: mediaType movido para dentro de @Content
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = AvaliacaoDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Avaliação não encontrada")
            })
    public ResponseEntity<AvaliacaoDTO> buscarPorId(
            @Parameter(description = "ID da avaliação") @PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.buscarPorId(id));
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Atualiza uma avaliação existente.
     *
     * @param id O ID da avaliação a ser atualizada.
     * @param dto O DTO contendo os dados atualizados da avaliação.
     * @return ResponseEntity com a AvaliacaoDTO atualizada e status HTTP 200 (OK), ou 404 (Not Found).
     */
    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma avaliação",
            description = "Modifica o conteúdo (nota e/ou comentário) de uma avaliação existente.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Avaliação atualizada com sucesso",
                            // CORREÇÃO: mediaType movido para dentro de @Content
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = AvaliacaoDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Avaliação não encontrada")
            })
    public ResponseEntity<AvaliacaoDTO> atualizar(
            @Parameter(description = "ID da avaliação a ser atualizada") @PathVariable Long id, @RequestBody AvaliacaoDTO dto) {
        try {
            return ResponseEntity.ok(service.atualizar(id, dto));
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Deleta uma avaliação do sistema pelo seu ID.
     *
     * @param id O ID da avaliação a ser deletada.
     * @return ResponseEntity com status HTTP 204 (No Content) em caso de sucesso, ou 404 (Not Found).
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta uma avaliação",
            description = "Remove uma avaliação permanentemente do sistema.",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Avaliação deletada com sucesso (No Content)"),
                    @ApiResponse(responseCode = "404", description = "Avaliação não encontrada")
            })
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID da avaliação a ser deletada") @PathVariable Long id) {
        try {
            service.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
