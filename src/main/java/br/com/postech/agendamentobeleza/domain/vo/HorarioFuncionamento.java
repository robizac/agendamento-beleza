package br.com.postech.agendamentobeleza.domain.vo;

import java.time.LocalTime;

/**
 * Representa um único horário de funcionamento.
 * A validação de "abertura não pode ser depois do fechamento"
 * deve ser feita na classe de domínio Estabelecimento.
 */
public record HorarioFuncionamento(LocalTime horario) {}
