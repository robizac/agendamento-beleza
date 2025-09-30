package br.com.postech.agendamentobeleza.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

/**
 * Representa a Entidade de Domínio "Estabelecimento" no contexto do agendamento de beleza.
 * Esta classe é tratada como um Value Object por ser **imutável** (seus atributos são finais)
 * e qualquer alteração resulta na criação de uma nova instância através do método {@code atualizar}.
 *
 * @implNote O uso de {@code final} e {@code AllArgsConstructor} de Lombok reforça sua imutabilidade.
 */
@Getter
@AllArgsConstructor
public class Estabelecimento {
    /**
     * Identificador único do estabelecimento. Pode ser nulo se o objeto ainda não foi persistido.
     */
    private final Long id;
    /**
     * Nome comercial do estabelecimento.
     */
    private final String nome;
    /**
     * Rua/endereço do estabelecimento.
     */
    private final String rua;
    /**
     * Cidade onde o estabelecimento está localizado.
     */
    private final String cidade;
    /**
     * Estado (UF) onde o estabelecimento está localizado.
     */
    private final String estado;
    /**
     * Código de Endereçamento Postal (CEP).
     */
    private final String cep;
    /**
     * Horário de abertura diário.
     */
    private final HorarioFuncionamento horarioAbertura;
    /**
     * Horário de fechamento diário.
     */
    private final HorarioFuncionamento horarioFechamento;
    /**
     * Lista de URLs ou identificadores das fotos do estabelecimento.
     */
    private final List<String> fotos;

    /**
     * Cria uma nova instância de {@code Estabelecimento} com base nos dados fornecidos,
     * mantendo o ID original. Este método garante a **imutabilidade** do objeto de domínio.
     *
     * @param nome Novo nome.
     * @param rua Nova rua.
     * @param cidade Nova cidade.
     * @param estado Novo estado.
     * @param cep Novo CEP.
     * @param horarioAbertura Novo horário de abertura.
     * @param horarioFechamento Novo horário de fechamento.
     * @param fotos Novas fotos.
     * @return Uma nova instância de {@code Estabelecimento} com os dados atualizados.
     */
    public Estabelecimento atualizar(String nome, String rua, String cidade, String estado, String cep,
                                     HorarioFuncionamento horarioAbertura, HorarioFuncionamento horarioFechamento,
                                     List<String> fotos) {
        return new Estabelecimento(
                this.id,
                nome,
                rua,
                cidade,
                estado,
                cep,
                horarioAbertura,
                horarioFechamento,
                fotos
        );
    }
}
