package br.com.postech.agendamentobeleza.domain.vo;

import lombok.Getter;

/**
 * Representa o Value Object Telefone.
 * <p>
 * Este objeto encapsula o valor do número de telefone e garante que o número
 * seja sempre válido de acordo com as regras de negócio definidas no construtor.
 * Value Objects devem ser imutáveis e ter métodos equals/hashCode baseados em seus atributos.
 */
@Getter
public class Telefone {

    /**
     * O número de telefone validado e formatado (apenas dígitos).
     */
    private final String numero;

    /**
     * Construtor que inicializa e valida o número de telefone.
     *
     * @param numero A string contendo o número de telefone (pode incluir caracteres não numéricos).
     * @throws IllegalArgumentException Se o número fornecido for nulo, ou não tiver entre 10 e 11 dígitos válidos.
     */
    public Telefone(String numero) {
        if (!isTelefoneValido(numero)) {
            throw new IllegalArgumentException("Telefone inválido. Deve conter 10 ou 11 dígitos numéricos.");
        }
        // Armazena apenas os dígitos limpos para consistência
        this.numero = numero.replaceAll("[^0-9]", "");
    }

    /**
     * Verifica se o número de telefone fornecido atende aos critérios de validade.
     *
     * @param numero O número de telefone a ser validado.
     * @return {@code true} se o telefone for válido, {@code false} caso contrário.
     */
    private boolean isTelefoneValido(String numero) {
        // Validação: verifica se a string não é nula, e se, após remover caracteres
        // não numéricos, possui 10 (fixo) ou 11 (celular) dígitos.
        if (numero == null) {
            return false;
        }
        String numeroLimpo = numero.replaceAll("[^0-9]", "");
        return numeroLimpo.matches("^\\d{10,11}$");
    }

    // --- Sugestões de Refatoração para Value Object ---

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Telefone telefone = (Telefone) o;
        return numero.equals(telefone.numero);
    }

    @Override
    public int hashCode() {
        return numero.hashCode();
    }

    @Override
    public String toString() {
        // Retorna o número em um formato legível
        return "(" + numero.substring(0, 2) + ") " + numero.substring(2, numero.length() - 4) + "-" + numero.substring(numero.length() - 4);
    }
}
