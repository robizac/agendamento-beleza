package br.com.postech.agendamentobeleza.infrastructure.entity;

import br.com.postech.agendamentobeleza.domain.vo.StatusAgendamento;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Representa a entidade de persistência para Agendamento, mapeada para a tabela 'agendamentos' no banco de dados.
 *
 * <p>Esta classe faz parte da camada de Infraestrutura e é utilizada pelo JPA
 * para realizar operações de CRUD e consultas.</p>
 */
@Entity
@Table(name = "agendamentos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgendamentoEntity {

    /**
     * Identificador único do agendamento (Chave Primária).
     *
     * <p>Configurado para ser auto-gerado pelo banco de dados (estratégia IDENTITY).</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Data e hora programada para o agendamento.
     */
    private LocalDateTime dataHora;

    /**
     * O status do agendamento (CONFIRMADO, CANCELADO, etc.).
     *
     * <p>A anotação {@code @Enumerated(EnumType.STRING)} garante que o status
     * seja persistido como uma String no banco de dados, e não como um índice numérico.</p>
     */
    @Enumerated(EnumType.STRING)
    private StatusAgendamento status;

    /**
     * ID de referência ao Serviço agendado.
     */
    private Long servicoId;

    /**
     * ID de referência ao Profissional que irá executar o serviço.
     */
    private Long profissionalId;

    /**
     * ID de referência ao Cliente que realizou o agendamento.
     */
    private Long clienteId;

    /**
     * Verifica a igualdade entre objetos baseada unicamente no campo {@code id}.
     *
     * @param o O objeto a ser comparado.
     * @return {@code true} se os IDs forem iguais, {@code false} caso contrário.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AgendamentoEntity that = (AgendamentoEntity) o;
        return Objects.equals(id, that.id);
    }

    /**
     * Gera o código hash baseado unicamente no campo {@code id}.
     *
     * @return O valor do hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
