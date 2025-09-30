package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.adapter.mapper.AgendamentoMapper;
import br.com.postech.agendamentobeleza.domain.vo.Agendamento;
import br.com.postech.agendamentobeleza.domain.vo.StatusAgendamento;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementação do contrato {@code AgendamentoRepository} do Domínio.
 *
 * <p>Esta classe faz parte da camada de Infraestrutura, sendo responsável por traduzir
 * as operações de repositório do Domínio para as chamadas de persistência (JPA).</p>
 * <p>Utiliza o {@link AgendamentoMapper} para converter entre objetos de domínio (VO)
 * e entidades de persistência (Entity).</p>
 */
@Component
@RequiredArgsConstructor
public class AgendamentoRepositoryImpl implements br.com.postech.agendamentobeleza.domain.repository.AgendamentoRepository {

    /**
     * Repositório JPA para interação direta com o banco de dados.
     * Injetado via construtor graças à anotação {@code @RequiredArgsConstructor} do Lombok.
     */
    private final JpaAgendamentoRepository jpaRepository;

    /**
     * Persiste um novo agendamento no banco de dados.
     *
     * @param agendamento O objeto de domínio {@link Agendamento} a ser salvo.
     * @return O objeto de domínio salvo e atualizado com o ID gerado.
     */
    @Override
    public Agendamento agendar(Agendamento agendamento) {
        var entity = AgendamentoMapper.toEntity(agendamento);
        var salvo = jpaRepository.save(entity);
        return AgendamentoMapper.toDomain(salvo);
    }

    /**
     * Busca todos os agendamentos persistidos no banco de dados.
     *
     * @return Uma lista de objetos de domínio {@link Agendamento}.
     */
    @Override
    public List<Agendamento> listarTodos() {
        return jpaRepository.findAll().stream()
                .map(AgendamentoMapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Busca um agendamento específico pelo seu identificador único.
     *
     * @param id O ID do agendamento a ser buscado.
     * @return Um {@code Optional} contendo o {@link Agendamento} se encontrado, ou vazio.
     */
    @Override
    public Optional<Agendamento> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(AgendamentoMapper::toDomain);
    }

    /**
     * Atualiza a data e hora de um agendamento existente (reagendamento).
     *
     * <p>Busca a entidade pelo ID, atualiza apenas o campo {@code dataHora}
     * com o valor fornecido no objeto de domínio e persiste a alteração.</p>
     *
     * @param agendamento O objeto de domínio {@link Agendamento} contendo o ID e a nova data/hora.
     * @return O objeto de domínio atualizado.
     * @throws RuntimeException Se o agendamento com o ID fornecido não for encontrado.
     */
    @Override
    public Agendamento reagendar(Agendamento agendamento) {
        var entity = jpaRepository.findById(agendamento.getId())
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado para reagendamento"));

        entity.setDataHora(agendamento.getDataHora());
        var salvo = jpaRepository.save(entity);
        return AgendamentoMapper.toDomain(salvo);
    }

    /**
     * Altera o status de um agendamento para {@link StatusAgendamento#CANCELADO}.
     *
     * <p>Busca a entidade pelo ID, define explicitamente o status como CANCELADO
     * e persiste a mudança.</p>
     *
     * @param agendamento O objeto de domínio {@link Agendamento} contendo o ID do agendamento.
     * @return O objeto de domínio atualizado com o status de cancelamento.
     * @throws RuntimeException Se o agendamento com o ID fornecido não for encontrado.
     */
    @Override
    public Agendamento cancelar(Agendamento agendamento) {
        var entity = jpaRepository.findById(agendamento.getId())
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado para cancelamento"));

        entity.setStatus(StatusAgendamento.CANCELADO);
        var salvo = jpaRepository.save(entity);
        return AgendamentoMapper.toDomain(salvo);
    }
}
