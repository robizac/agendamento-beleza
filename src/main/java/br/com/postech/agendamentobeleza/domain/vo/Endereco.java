package br.com.postech.agendamentobeleza.domain.vo;

import java.util.Objects;

/**
 * Record (Value Object) que representa um endereço físico.
 *
 * <p>Como um Record, esta classe é imutável e é usada para encapsular dados
 * de endereço de forma segura e concisa. É ideal para ser utilizada em
 * atributos de entidades ou DTOs.</p>
 *
 * @param rua O nome da rua, número e complemento.
 * @param cidade O nome da cidade.
 * @param estado A sigla ou nome completo do estado.
 * @param cep O Código de Endereçamento Postal.
 */
public record Endereco(String rua, String cidade, String estado, String cep) {
    /**
     * Construtor compacto para garantir a imutabilidade e validar os campos
     * no momento da criação.
     *
     * @throws NullPointerException se qualquer um dos parâmetros (rua, cidade, estado, cep) for nulo.
     */
    public Endereco {
        Objects.requireNonNull(rua, "Rua não pode ser nula");
        Objects.requireNonNull(cidade, "Cidade não pode ser nula");
        Objects.requireNonNull(estado, "Estado não pode ser nulo");
        Objects.requireNonNull(cep, "CEP não pode ser nulo");
    }
}
