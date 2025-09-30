package br.com.postech.agendamentobeleza.adapter.controller;

import br.com.postech.agendamentobeleza.adapter.dto.EstabelecimentoDTO;
import br.com.postech.agendamentobeleza.domain.usecase.EstabelecimentoService;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST responsável por gerenciar operações CRUD (Criação, Leitura, Atualização e Deleção)
 * para a entidade Estabelecimento.
 * <p>
 * Utiliza o padrão DTO (Data Transfer Object) para entrada e saída de dados,
 * e delega a lógica de negócio para a interface {@link EstabelecimentoService}.
 */
@RestController
@RequestMapping("/estabelecimentos")
@RequiredArgsConstructor
@Validated
@Tag(name = "Estabelecimentos", description = "Endpoints para gestão de informações de estabelecimentos de beleza")
public class EstabelecimentoController {

    private final EstabelecimentoService service;

    /**
     * Cria um novo estabelecimento no sistema.
     *
     * @param dto O DTO contendo os dados do estabelecimento a ser criado.
     * @return {@link ResponseEntity} contendo o DTO do estabelecimento criado com status 201 (Created).
     */
    @Operation(summary = "Cria um novo estabelecimento", description = "Recebe os dados de um estabelecimento e o persiste no sistema.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Estabelecimento criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida (dados incompletos ou incorretos)"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @PostMapping
    public ResponseEntity<EstabelecimentoDTO> criarEstabelecimento(@RequestBody EstabelecimentoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvarEstabelecimento(dto));
    }

    /**
     * Lista todos os estabelecimentos cadastrados.
     *
     * @return {@link ResponseEntity} contendo uma lista de {@link EstabelecimentoDTO} com status 200 (OK).
     */
    @Operation(summary = "Lista todos os estabelecimentos", description = "Retorna uma lista de todos os estabelecimentos cadastrados.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de estabelecimentos retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping
    public ResponseEntity<List<EstabelecimentoDTO>> listarEstabelecimentos() {
        return ResponseEntity.ok(service.listarEstabelecimentos());
    }

    /**
     * Obtém os detalhes de um estabelecimento específico pelo seu ID.
     *
     * @param id O ID do estabelecimento a ser buscado.
     * @return {@link ResponseEntity} contendo o {@link EstabelecimentoDTO} com status 200 (OK),
     * ou status 404 (Not Found) se o ID não for encontrado.
     */
    @Operation(summary = "Busca estabelecimento por ID", description = "Retorna os dados de um estabelecimento a partir do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estabelecimento encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Estabelecimento não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<EstabelecimentoDTO> obterEstabelecimentoPorId(
            @Parameter(description = "ID do estabelecimento para busca") @PathVariable Long id) {
        try {
            EstabelecimentoDTO dto = service.obterEstabelecimentoPorId(id);
            return ResponseEntity.ok(dto);
        } catch (RecursoNaoEncontradoException e) {
            // Retorna 404 Not Found se o recurso não for encontrado
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Atualiza os dados de um estabelecimento existente.
     *
     * @param id O ID do estabelecimento a ser atualizado.
     * @param dto O DTO contendo os novos dados do estabelecimento.
     * @return {@link ResponseEntity} contendo o DTO do estabelecimento atualizado com status 200 (OK),
     * ou status 404 (Not Found) se o ID não for encontrado.
     */
    @Operation(summary = "Atualiza um estabelecimento por ID", description = "Atualiza os dados de um estabelecimento existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estabelecimento atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida (dados incompletos ou incorretos)"),
            @ApiResponse(responseCode = "404", description = "Estabelecimento não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<EstabelecimentoDTO> atualizarEstabelecimento(
            @Parameter(description = "ID do estabelecimento a ser atualizado") @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Novos dados do estabelecimento") @RequestBody EstabelecimentoDTO dto) {
        try {
            EstabelecimentoDTO estabelecimentoAtualizado = service.atualizarEstabelecimento(id, dto);
            return ResponseEntity.ok(estabelecimentoAtualizado);
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Deleta um estabelecimento pelo seu ID.
     *
     * @param id O ID do estabelecimento a ser deletado.
     * @return {@link ResponseEntity} com status 204 (No Content) em caso de sucesso,
     * ou status 404 (Not Found) se o ID não for encontrado.
     */
    @Operation(summary = "Deleta um estabelecimento por ID", description = "Remove um estabelecimento do sistema a partir do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Estabelecimento deletado com sucesso (sem conteúdo)"),
            @ApiResponse(responseCode = "404", description = "Estabelecimento não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEstabelecimento(
            @Parameter(description = "ID do estabelecimento a ser deletado") @PathVariable Long id) {
        try {
            service.deletarEstabelecimento(id);
            return ResponseEntity.noContent().build();
        } catch (RecursoNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
