package br.com.postech.agendamentobeleza.adapter.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.io.Serializable;

/**
 * Data Transfer Object (DTO) para Avaliação.
 * <p>
 * Este record é usado para a transferência de dados de entrada e saída
 * da API, representando a avaliação de um cliente para um serviço ou estabelecimento.
 * Contém validações básicas para garantir a integridade dos dados recebidos.
 * </p>
 */
@Builder
public record AvaliacaoDTO(
        /*
         * Identificador único da avaliação.
         * Nulo em operações de criação (POST) e preenchido em operações de leitura/atualização.
         */
        Long id,

        /*
         * Nota atribuída pelo cliente.
         * Deve ser um valor entre 1 (mínimo) e 5 (máximo).
         * É obrigatória na criação/atualização.
         */
        @NotNull(message = "A nota é obrigatória.")
        @Min(value = 1, message = "A nota deve ser no mínimo 1.")
        @Max(value = 5, message = "A nota deve ser no máximo 5.")
        Integer nota,

        /*
         * Comentário de texto livre do cliente sobre a experiência.
         * Não pode ser vazio ou consistir apenas de espaços em branco.
         */
        @NotBlank(message = "O comentário é obrigatório.")
        String comentario,

        /*
         * Identificador do cliente que realizou a avaliação.
         * É obrigatório para vincular a avaliação ao autor.
         */
        @NotNull(message = "O ID do cliente é obrigatório.")
        Long clienteId,

        /*
         * Identificador do estabelecimento avaliado.
         * É obrigatório para vincular a avaliação ao local/serviço.
         */
        @NotNull(message = "O ID do estabelecimento é obrigatório.")
        Long estabelecimentoId
) implements Serializable {}
