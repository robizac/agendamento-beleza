package br.com.postech.agendamentobeleza.adapter.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.io.Serializable;

/**
 * Record DTO (Data Transfer Object) para representar um Serviço
 * oferecido pelo estabelecimento de beleza.
 *
 * <p>Utilizado para comunicação de dados nas operações da API REST.</p>
 * <p>Contém validações básicas de campos usando as anotações Jakarta Validation.</p>
 */
@Schema(description = "DTO que representa um Serviço de beleza para operações de API.")
public record ServicoDTO(
        /*
         * Identificador único do serviço. É gerado pelo sistema.
         */
        @Schema(description = "ID único do serviço (gerado pelo sistema).", example = "1")
        Long id,

        /*
         * Nome do serviço. Não pode ser vazio ou nulo.
         */
        @NotBlank(message = "O nome é obrigatório")
        @Schema(description = "Nome do serviço, ex: 'Corte Feminino'", example = "Corte de Cabelo")
        String nome,

        /*
         * Descrição detalhada do serviço. Opcional.
         */
        @Schema(description = "Descrição detalhada do que o serviço inclui.", example = "Lavagem, corte e finalização com secador.")
        String descricao,

        /*
         * Preço do serviço. Não pode ser nulo e deve ser positivo ou zero.
         */
        @NotNull(message = "O preço é obrigatório")
        @PositiveOrZero(message = "O preço deve ser um valor positivo ou zero")
        @Schema(description = "Preço do serviço em Reais (R$).", example = "85.50")
        Double preco,

        /*
         * ID do estabelecimento ao qual este serviço pertence.
         */
        @Schema(description = "ID do estabelecimento proprietário deste serviço.", example = "42")
        Long estabelecimentoId
) implements Serializable {}
