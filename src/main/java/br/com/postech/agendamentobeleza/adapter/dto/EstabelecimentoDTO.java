package br.com.postech.agendamentobeleza.adapter.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalTime;
import java.util.List;

/**
 * Record DTO (Data Transfer Object) para representar os dados de um estabelecimento de beleza.
 * Utilizado para transferência de dados entre a camada de API e a camada de serviço.
 */
@Schema(description = "Estrutura de dados para o Estabelecimento de Beleza")
public record EstabelecimentoDTO(
        @Schema(description = "Identificador único do estabelecimento (gerado pelo sistema)", example = "1")
        Long id,

        @NotBlank(message = "Nome é obrigatório")
        @Schema(description = "Nome do estabelecimento", example = "Salão Elegance", required = true)
        String nome,

        @Schema(description = "Rua ou endereço do estabelecimento", example = "Av. Paulista, 1000")
        String rua,

        @Schema(description = "Cidade onde o estabelecimento está localizado", example = "São Paulo")
        String cidade,

        @Schema(description = "Estado (UF) onde o estabelecimento está localizado", example = "SP")
        String estado,

        @Schema(description = "CEP do endereço do estabelecimento", example = "01000-000")
        String cep,

        @NotNull(message = "Horário de abertura é obrigatório")
        @Schema(description = "Horário de abertura do estabelecimento", example = "09:00:00", required = true)
        LocalTime horarioAbertura,

        @NotNull(message = "Horário de fechamento é obrigatório")
        @Schema(description = "Horário de fechamento do estabelecimento", example = "18:00:00", required = true)
        LocalTime horarioFechamento,

        @Schema(description = "Lista de URLs de fotos do estabelecimento")
        List<String> fotos
) {}
