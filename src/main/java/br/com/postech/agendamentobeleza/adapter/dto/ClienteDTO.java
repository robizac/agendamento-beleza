package br.com.postech.agendamentobeleza.adapter.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Data Transfer Object (DTO) que representa um Cliente no sistema, incluindo seu identificador.
 * Este record é utilizado tanto para retornar dados de clientes em operações de leitura (GET)
 * quanto para receber dados completos em operações de atualização (PUT).
 *
 * @param id O identificador único do cliente, gerado pelo sistema.
 * @param nome O nome completo do cliente. Deve ter entre 3 e 100 caracteres.
 * @param email O endereço de email do cliente, validado para o formato correto.
 * @param telefone O número de telefone de contato do cliente, incluindo DDD.
 */
@Schema(description = "DTO que representa um Cliente completo no sistema (inclui ID)")
public record ClienteDTO(
        @Schema(description = "ID único do cliente", example = "1")
        Long id,

        @Schema(description = "Nome do cliente", example = "João da Silva")
        @NotBlank(message = "Nome é obrigatório")
        @Size(min = 3, max = 100)
        String nome,

        @Schema(description = "E-mail do cliente", example = "joao.silva@example.com")
        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email inválido")
        String email,

        @Schema(description = "Telefone do cliente no formato (DD) 9XXXX-XXXX", example = "(11) 98765-4321")
        @NotBlank(message = "Telefone é obrigatório")
        String telefone
) {}
