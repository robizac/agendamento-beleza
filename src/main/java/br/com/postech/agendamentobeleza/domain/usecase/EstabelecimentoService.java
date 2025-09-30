package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.EstabelecimentoDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.EstabelecimentoMapper;
import br.com.postech.agendamentobeleza.domain.exception.EstabelecimentoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.EstabelecimentoRepository;
import br.com.postech.agendamentobeleza.domain.vo.HorarioFuncionamento;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe de Serviço (Use Case) responsável por coordenar as operações de negócio
 * relacionadas a {@link br.com.postech.agendamentobeleza.domain.vo.Estabelecimento}.
 * Este serviço interage com o {@link EstabelecimentoRepository} para persistência
 * e com o {@link EstabelecimentoMapper} para conversão entre DTOs e objetos de domínio.
 */
@Service
@RequiredArgsConstructor
public class EstabelecimentoService {

    /**
     * O repositório injetado para acesso à camada de persistência.
     */
    private final EstabelecimentoRepository repository;

    /**
     * Salva um novo estabelecimento ou atualiza um existente na base de dados.
     * Realiza a conversão do DTO para o objeto de domínio antes de salvar.
     *
     * @param dto O DTO contendo os dados do estabelecimento a ser salvo.
     * @return O DTO do estabelecimento salvo, incluindo o ID gerado (se for uma nova inserção).
     */
    public EstabelecimentoDTO salvarEstabelecimento(EstabelecimentoDTO dto) {
        var domain = EstabelecimentoMapper.toDomain(dto);
        var salvo = repository.salvar(domain);
        return EstabelecimentoMapper.toDTO(salvo);
    }

    /**
     * Lista todos os estabelecimentos registrados na base de dados.
     *
     * @return Uma lista de {@link EstabelecimentoDTO}s.
     */
    public List<EstabelecimentoDTO> listarEstabelecimentos() {
        return repository.listarTodos().stream()
                .map(EstabelecimentoMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Obtém um estabelecimento pelo seu identificador único.
     *
     * @param id O ID do estabelecimento.
     * @return O {@link EstabelecimentoDTO} correspondente ao ID.
     * @throws EstabelecimentoNaoEncontradoException Se o estabelecimento não for encontrado.
     */
    public EstabelecimentoDTO obterEstabelecimentoPorId(Long id) {
        var domain = repository.buscarPorId(id)
                .orElseThrow(() -> new EstabelecimentoNaoEncontradoException("Estabelecimento não encontrado com o ID: " + id));
        return EstabelecimentoMapper.toDTO(domain);
    }

    /**
     * Atualiza completamente os dados de um estabelecimento existente.
     * O método primeiro busca o registro existente e, se encontrado, aplica as atualizações
     * e o salva novamente.
     *
     * @param id O ID do estabelecimento a ser atualizado.
     * @param dto O DTO com os novos dados do estabelecimento.
     * @return O DTO do estabelecimento atualizado.
     * @throws EstabelecimentoNaoEncontradoException Se o estabelecimento com o ID fornecido não existir.
     */
    public EstabelecimentoDTO atualizarEstabelecimento(Long id, EstabelecimentoDTO dto) {
        var existente = repository.buscarPorId(id)
                .orElseThrow(() -> new EstabelecimentoNaoEncontradoException("Estabelecimento não encontrado com o ID: " + id));

        // Note: Assumindo que o Estabelecimento (Domain VO) possui um método 'atualizar'
        // que aplica as regras de negócio de atualização e retorna uma nova instância
        // ou a instância modificada.
        var domainAtualizado = existente.atualizar(
                dto.nome(),
                dto.rua(),
                dto.cidade(),
                dto.estado(),
                dto.cep(),
                new HorarioFuncionamento(dto.horarioAbertura()),
                new HorarioFuncionamento(dto.horarioFechamento()),
                dto.fotos());

        var salvo = repository.salvar(domainAtualizado);
        return EstabelecimentoMapper.toDTO(salvo);
    }

    /**
     * Remove um estabelecimento da base de dados pelo seu identificador único.
     *
     * @param id O ID do estabelecimento a ser deletado.
     */
    public void deletarEstabelecimento(Long id) {
        repository.deletar(id);
    }
}
