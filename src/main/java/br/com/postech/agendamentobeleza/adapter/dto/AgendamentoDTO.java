package br.com.postech.agendamentobeleza.adapter.dto;

import br.com.postech.agendamentobeleza.domain.vo.StatusAgendamento;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Record DTO (Data Transfer Object) utilizado para a transferência de dados de Agendamento
 * entre as camadas do sistema (e para a API REST).
 *
 * <p>Implementa {@code Serializable} para compatibilidade com comunicação em rede e cache.</p>
 *
 * @param id O identificador único do agendamento. Pode ser nulo na criação.
 * @param dataHora A data e hora exatas do agendamento.
 * Deve ser no presente ou futuro (validação {@link FutureOrPresent}).
 * É obrigatória (validação {@link NotNull}).
 * @param status O status atual do agendamento (ex: PENDENTE, CONFIRMADO, CANCELADO).
 * @param servicoId O ID do serviço que foi agendado. É obrigatório (validação {@link NotNull}).
 * @param profissionalId O ID do profissional responsável por executar o serviço. É obrigatório (validação {@link NotNull}).
 * @param clienteId O ID do cliente para quem o serviço foi agendado. É obrigatório (validação {@link NotNull}).
 */
public record AgendamentoDTO(
        Long id,
        @NotNull(message = "A data e hora do agendamento são obrigatórias.")
        @FutureOrPresent(message = "A data do agendamento deve ser no presente ou futuro.")
        LocalDateTime dataHora,
        StatusAgendamento status,
        @NotNull(message = "O serviço é obrigatório.")
        Long servicoId,
        @NotNull(message = "O profissional é obrigatório.")
        Long profissionalId,
        @NotNull(message = "O cliente é obrigatório.")
        Long clienteId
) implements Serializable {}
