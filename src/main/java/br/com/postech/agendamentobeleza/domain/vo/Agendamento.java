package br.com.postech.agendamentobeleza.domain.vo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Representa a entidade de domínio principal para um Agendamento.
 *
 * <p>Contém os dados e a lógica de negócio central para manipulação do estado
 * e da data/hora de um agendamento.</p>
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Agendamento {

    /**
     * Identificador único do agendamento.
     */
    private Long id;

    /**
     * Data e hora do agendamento.
     */
    private LocalDateTime dataHora;

    /**
     * O status atual do agendamento (e.g., CONFIRMADO, CANCELADO, CONCLUIDO).
     */
    private StatusAgendamento status;

    /**
     * ID do serviço que foi agendado.
     */
    private Long servicoId;

    /**
     * ID do profissional responsável por realizar o serviço.
     */
    private Long profissionalId;

    /**
     * ID do cliente que realizou o agendamento.
     */
    private Long clienteId;

    /**
     * Atualiza a data e hora do agendamento (reagendamento).
     *
     * <p>Esta operação é permitida apenas se o status atual for {@link StatusAgendamento#CONFIRMADO}.</p>
     *
     * @param novaData A nova {@link LocalDateTime} para o agendamento.
     * @return A própria instância de Agendamento atualizada.
     * @throws IllegalStateException Se o agendamento não estiver no status CONFIRMADO.
     */
    public Agendamento reagendar(LocalDateTime novaData) {
        if (this.status != StatusAgendamento.CONFIRMADO) {
            throw new IllegalStateException("Só é possível reagendar agendamentos confirmados.");
        }
        this.dataHora = novaData;
        return this;
    }

    /**
     * Altera o status do agendamento para {@link StatusAgendamento#CANCELADO}.
     *
     * <p>Previne que um agendamento já cancelado seja cancelado novamente.</p>
     *
     * @return A própria instância de Agendamento com o status atualizado.
     * @throws IllegalStateException Se o agendamento já estiver no status CANCELADO.
     */
    public Agendamento cancelar() {
        if (this.status == StatusAgendamento.CANCELADO) {
            throw new IllegalStateException("Agendamento já está cancelado.");
        }
        this.status = StatusAgendamento.CANCELADO;
        return this;
    }

    /**
     * Verifica se dois objetos Agendamento são iguais baseando-se no campo {@code id}.
     *
     * @param o O objeto a ser comparado.
     * @return {@code true} se os objetos forem considerados iguais, {@code false} caso contrário.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agendamento that = (Agendamento) o;
        return Objects.equals(id, that.id);
    }

    /**
     * Gera um código hash para o objeto Agendamento baseado no campo {@code id}.
     *
     * @return O valor do hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
