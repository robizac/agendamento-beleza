package br.com.postech.agendamentobeleza.adapter.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * Data Transfer Object (DTO) utilizado para a criação de um novo cliente.
 * Este record encapsula os dados necessários para o cadastro (nome, email, telefone),
 * excluindo o ID gerado automaticamente pelo sistema.
 *
 * @param nome O nome completo do cliente. É obrigatório e não pode estar em branco.
 * @param email O endereço de email do cliente. É obrigatório e não pode estar em branco.
 * @param telefone O número de telefone de contato do cliente, incluindo DDD. É obrigatório.
 */
@Schema(description = "DTO para criar um novo cliente")
public record ClienteCreationDTO(
        @Schema(description = "Nome do cliente", example = "João da Silva")
        @NotBlank(message = "O nome não pode estar em branco")
        String nome,

        @Schema(description = "E-mail do cliente", example = "joao.silva@example.com")
        @NotBlank(message = "O e-mail não pode estar em branco")
        String email,

        @Schema(description = "Telefone do cliente no formato (DD) 9XXXX-XXXX", example = "(11) 98765-4321")
        @NotBlank(message = "O telefone não pode estar em branco")
        String telefone) {
}
