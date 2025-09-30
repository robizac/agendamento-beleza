package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.AgendamentoDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.AgendamentoMapper;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Camada de Serviço (Use Case) responsável por coordenar as operações de negócio
 * relacionadas à entidade Agendamento.
 *
 * <p>Esta classe realiza a conversão entre DTOs e objetos de domínio,
 * aplica a lógica de negócio específica e interage com o {@link AgendamentoRepository}.</p>
 */
@Service
@RequiredArgsConstructor
public class AgendamentoService {

    /**
     * O repositório responsável pela persistência dos dados de agendamento.
     */
    private final AgendamentoRepository repository;

    /**
     * Cria e persiste um novo agendamento.
     *
     * <p>Realiza a conversão do DTO para o objeto de domínio, chama o repositório
     * para persistir e converte o resultado de volta para DTO.</p>
     *
     * @param dto O DTO contendo os dados para o novo agendamento.
     * @return O DTO do agendamento salvo, incluindo o ID gerado.
     */
    public AgendamentoDTO agendar(AgendamentoDTO dto) {
        var domain = AgendamentoMapper.toDomain(dto);
        var salvo = repository.agendar(domain);
        return AgendamentoMapper.toDTO(salvo);
    }

    /**
     * Recupera a lista completa de todos os agendamentos existentes.
     *
     * @return Uma lista de {@link AgendamentoDTO}.
     */
    public List<AgendamentoDTO> listarTodos() {
        return repository.listarTodos().stream()
                .map(AgendamentoMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Busca um agendamento específico pelo seu ID.
     *
     * @param id O identificador único do agendamento.
     * @return O {@link AgendamentoDTO} correspondente.
     * @throws RecursoNaoEncontradoException Se o agendamento com o ID fornecido não for encontrado.
     */
    public AgendamentoDTO buscarPorId(Long id) {
        var domain = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Agendamento não encontrado com o ID: " + id));
        return AgendamentoMapper.toDTO(domain);
    }

    /**
     * Reagenda um agendamento existente para uma nova data e hora.
     *
     * <p>Busca o agendamento, aplica a lógica de reagendamento (delegada ao objeto de domínio),
     * e persiste a alteração.</p>
     *
     * @param id O ID do agendamento a ser reagendado.
     * @param novaData A nova data e hora para o agendamento.
     * @return O DTO do agendamento atualizado.
     * @throws RecursoNaoEncontradoException Se o agendamento com o ID fornecido não for encontrado.
     */
    public AgendamentoDTO reagendar(Long id, LocalDateTime novaData) {
        var existente = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Agendamento não encontrado com o ID: " + id));

        var domainAtualizado = existente.reagendar(novaData);
        var salvo = repository.reagendar(domainAtualizado);
        return AgendamentoMapper.toDTO(salvo);
    }

    /**
     * Cancela um agendamento existente pelo seu ID.
     *
     * <p>Busca o agendamento, aplica a lógica de cancelamento (delegada ao objeto de domínio),
     * e persiste a alteração de status.</p>
     *
     * @param id O ID do agendamento a ser cancelado.
     * @return O DTO do agendamento com o status de cancelado.
     * @throws RecursoNaoEncontradoException Se o agendamento com o ID fornecido não for encontrado.
     */
    public AgendamentoDTO cancelar(Long id) {
        var existente = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Agendamento não encontrado com o ID: " + id));

        var domainAtualizado = existente.cancelar();
        var salvo = repository.cancelar(domainAtualizado);
        return AgendamentoMapper.toDTO(salvo);
    }
}
