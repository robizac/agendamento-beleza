package br.com.postech.agendamentobeleza.domain.vo;

/**
 * Define os possíveis estados no ciclo de vida de um agendamento.
 * Cada status indica em qual etapa o agendamento se encontra, desde a criação
 * até a conclusão ou cancelamento.
 */
public enum StatusAgendamento {
    /**
     * O agendamento foi criado e está aguardando confirmação (manual ou automática).
     * É o estado inicial.
     */
    PENDENTE,

    /**
     * O agendamento foi revisado e aceito. O serviço será realizado.
     */
    CONFIRMADO,

    /**
     * O serviço foi executado e o agendamento foi finalizado com sucesso.
     */
    CONCLUIDO,

    /**
     * O agendamento foi cancelado pelo cliente ou pelo estabelecimento antes da execução.
     */
    CANCELADO
}
