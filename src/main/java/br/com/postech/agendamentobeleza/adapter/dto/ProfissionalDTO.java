package br.com.postech.agendamentobeleza.adapter.dto;

// Imports de Validação
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
// Imports do Swagger (OpenAPI)
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * DTO (Data Transfer Object) que representa as informações de um Profissional.
 * <p>
 * Este Record é usado para o tráfego de dados de Profissionais entre o Controller e a camada de Serviço,
 * e contém as anotações de validação e de documentação OpenAPI (Swagger).
 */
@Schema(description = "Estrutura de dados para o Profissional")
public record ProfissionalDTO(
        /*
         * Identificador único do profissional.
         */
        @Schema(description = "ID único do profissional (gerado pelo sistema)", example = "10")
        Long id,

        /*
         * Nome completo ou nome artístico do profissional.
         */
        @NotBlank(message = "Nome é obrigatório")
        @Schema(description = "Nome do profissional", example = "Maria da Silva")
        String nome,

        /*
         * Estabelecimento onde o profissional trabalha.
         */
        @NotNull(message = "Estabelecimento é obrigatório")
        @Schema(description = "Detalhes do estabelecimento onde o profissional atua")
        EstabelecimentoDTO estabelecimento,

        /*
         * Lista de serviços que o profissional oferece.
         */
        @NotNull(message = "Serviços são obrigatórios")
        @Schema(description = "Lista de serviços oferecidos pelo profissional")
        List<ServicoDTO> servicos
) {}
