package br.com.postech.agendamentobeleza.domain.repository;

import br.com.postech.agendamentobeleza.domain.vo.Agendamento;

import java.util.List;
import java.util.Optional;

/**
 * Interface que define o contrato do Repositório para a entidade de domínio {@link Agendamento}.
 *
 * <p>Esta interface abstrai a camada de persistência, permitindo que a camada de domínio
 * se concentre na lógica de negócios sem se preocupar com a tecnologia de banco de dados subjacente.</p>
 */
public interface AgendamentoRepository {

    /**
     * Persiste um novo agendamento no sistema.
     *
     * @param agendamento O objeto {@link Agendamento} a ser persistido.
     * @return O Agendamento persistido, geralmente com o ID preenchido.
     */
    Agendamento agendar(Agendamento agendamento);

    /**
     * Lista todos os agendamentos existentes no sistema.
     *
     * @return Uma lista de objetos {@link Agendamento}.
     */
    List<Agendamento> listarTodos();

    /**
     * Busca um agendamento específico pelo seu identificador único.
     *
     * @param id O ID do agendamento a ser buscado.
     * @return Um {@link Optional} contendo o {@link Agendamento} se encontrado, ou um {@link Optional} vazio caso contrário.
     */
    Optional<Agendamento> buscarPorId(Long id);

    /**
     * Atualiza os detalhes de um agendamento existente (e.g., data/hora).
     *
     * @param agendamento O objeto {@link Agendamento} com as informações de reagendamento.
     * @return O Agendamento reagendado (atualizado).
     */
    Agendamento reagendar(Agendamento agendamento);

    /**
     * Altera o status de um agendamento para cancelado.
     *
     * @param agendamento O objeto {@link Agendamento} a ser cancelado.
     * @return O Agendamento com o status de cancelamento atualizado.
     */
    Agendamento cancelar(Agendamento agendamento);
}
