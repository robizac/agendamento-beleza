package br.com.postech.agendamentobeleza.domain.vo;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalTime;

/**
 * Representa uma faixa de tempo específica, definindo o horário de abertura e fechamento.
 * <p>
 * Esta classe é usada para mapear o período de funcionamento em um determinado dia.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
class FaixaHorario {
    /**
     * O horário em que o estabelecimento abre.
     */
    private LocalTime abertura;

    /**
     * O horário em que o estabelecimento fecha.
     */
    private LocalTime fechamento;
}
