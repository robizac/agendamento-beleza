package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.AgendamentoDTO;
import br.com.postech.agendamentobeleza.domain.usecase.AgendamentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Controlador REST para gerenciar operações de agendamento.
 * Expõe endpoints para agendar, listar, buscar, reagendar e cancelar horários.
 */
@RestController
@RequestMapping("/agendamentos")
@RequiredArgsConstructor // Gera construtor com argumentos obrigatórios (para injeção de dependência final)
@Validated // Permite validação de DTOs no controller
@Tag(name = "Agendamentos", description = "Endpoints para gerenciamento de horários de agendamento de serviços de beleza.")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    /**
     * Endpoint para criar um novo agendamento.
     * @param agendamentoDTO os dados do agendamento a ser criado.
     * @return ResponseEntity com o DTO do agendamento criado e status HTTP 201 (Created).
     */
    @Operation(summary = "Agenda um novo serviço", description = "Cria um novo agendamento na base de dados, validando conflitos de horário.")
    @ApiResponse(responseCode = "201", description = "Agendamento criado com sucesso",
            content = @Content(schema = @Schema(implementation = AgendamentoDTO.class)))
    @ApiResponse(responseCode = "400", description = "Dados inválidos ou conflito de horário (Bad Request)")
    @PostMapping
    public ResponseEntity<AgendamentoDTO> agendar(@RequestBody AgendamentoDTO agendamentoDTO) {
        try {
            AgendamentoDTO novoAgendamento = agendamentoService.agendar(agendamentoDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(novoAgendamento);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    /**
     * Endpoint para listar todos os agendamentos existentes.
     * @return ResponseEntity com uma lista de DTOs de agendamento e status HTTP 200 (OK).
     */
    @Operation(summary = "Lista todos os agendamentos", description = "Retorna uma lista completa de todos os agendamentos registrados.")
    @ApiResponse(responseCode = "200", description = "Lista de agendamentos recuperada com sucesso",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = AgendamentoDTO.class))))
    @GetMapping
    public ResponseEntity<List<AgendamentoDTO>> listar() {
        return ResponseEntity.ok(agendamentoService.listarTodos());
    }

    /**
     * Endpoint para buscar um agendamento por ID.
     * @param id o ID do agendamento a ser buscado.
     * @return ResponseEntity com o DTO do agendamento encontrado e status HTTP 200 (OK).
     * @throws ResponseStatusException se o agendamento não for encontrado.
     */
    @Operation(summary = "Busca agendamento por ID", description = "Retorna os detalhes de um agendamento específico.")
    @ApiResponse(responseCode = "200", description = "Agendamento encontrado com sucesso",
            content = @Content(schema = @Schema(implementation = AgendamentoDTO.class)))
    @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoDTO> buscar(
            @Parameter(description = "ID do agendamento", required = true)
            @PathVariable Long id) {
        try {
            return ResponseEntity.ok(agendamentoService.buscarPorId(id));
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Agendamento não encontrado para o ID: " + id);
        }
    }

    /**
     * Endpoint para reagendar um agendamento existente, atualizando a data.
     * @param id o ID do agendamento a ser reagendado.
     * @param novaData a nova data e hora do agendamento.
     * @return ResponseEntity com o DTO do agendamento atualizado e status HTTP 200 (OK).
     * @throws ResponseStatusException se o agendamento não for encontrado ou se a nova data for inválida.
     */
    @Operation(summary = "Reagenda um serviço", description = "Atualiza a data e hora de um agendamento existente, validando a nova data.")
    @ApiResponse(responseCode = "200", description = "Agendamento reagendado com sucesso",
            content = @Content(schema = @Schema(implementation = AgendamentoDTO.class)))
    @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    @ApiResponse(responseCode = "400", description = "Nova data inválida (ex: no passado ou conflitante)")
    @PatchMapping("/{id}/reagendar")
    public ResponseEntity<AgendamentoDTO> reagendar(
            @Parameter(description = "ID do agendamento", required = true)
            @PathVariable Long id,
            @RequestBody LocalDateTime novaData) {
        try {
            AgendamentoDTO agendamentoAtualizado = agendamentoService.reagendar(id, novaData);
            return ResponseEntity.ok(agendamentoAtualizado);
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Agendamento não encontrado para o ID: " + id);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    /**
     * Endpoint para cancelar um agendamento existente.
     * @param id o ID do agendamento a ser cancelado.
     * @return ResponseEntity sem corpo e com status HTTP 204 (No Content), indicando sucesso.
     * @throws ResponseStatusException se o agendamento não for encontrado.
     */
    @Operation(summary = "Cancela um agendamento", description = "Remove um agendamento específico da base de dados.")
    @ApiResponse(responseCode = "204", description = "Agendamento cancelado com sucesso (No Content)")
    @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelar(
            @Parameter(description = "ID do agendamento", required = true)
            @PathVariable Long id) {
        try {
            agendamentoService.cancelar(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Agendamento não encontrado para o ID: " + id);
        }
    }
}
