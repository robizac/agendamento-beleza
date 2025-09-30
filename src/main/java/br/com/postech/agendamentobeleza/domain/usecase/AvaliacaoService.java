package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.AvaliacaoDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.AvaliacaoMapper;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.AvaliacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço de aplicação (Use Case) que gerencia as operações de Avaliação.
 * <p>
 * Responsável por implementar as regras de negócio, manipular a persistência
 * através do {@link AvaliacaoRepository} e realizar a conversão de objetos
 * de e para {@link AvaliacaoDTO}.
 * </p>
 */
@Service
@RequiredArgsConstructor
public class AvaliacaoService {

    private final AvaliacaoRepository repository;

    /**
     * Cria uma nova avaliação no sistema.
     * <p>
     * Converte o DTO para o objeto de domínio, salva-o através do repositório
     * e retorna o objeto persistido convertido de volta para DTO.
     * </p>
     *
     * @param dto O DTO contendo os dados da nova avaliação.
     * @return O {@link AvaliacaoDTO} da avaliação recém-criada, incluindo o ID.
     */
    public AvaliacaoDTO criarAvaliacao(AvaliacaoDTO dto) {
        var domain = AvaliacaoMapper.toDomain(dto);
        var salvo = repository.salvar(domain);
        return AvaliacaoMapper.toDTO(salvo);
    }

    /**
     * Lista todas as avaliações registradas para um estabelecimento específico.
     *
     * @param estabelecimentoId O ID do estabelecimento.
     * @return Uma {@link List} de {@link AvaliacaoDTO}.
     */
    public List<AvaliacaoDTO> listarPorEstabelecimento(Long estabelecimentoId) {
        return repository.listarPorEstabelecimento(estabelecimentoId).stream()
                .map(AvaliacaoMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Busca uma avaliação pelo seu ID único.
     *
     * @param id O ID da avaliação a ser buscada.
     * @return O {@link AvaliacaoDTO} da avaliação encontrada.
     * @throws RecursoNaoEncontradoException Se nenhuma avaliação for encontrada com o ID fornecido.
     */
    public AvaliacaoDTO buscarPorId(Long id) {
        var domain = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Avaliação não encontrada com o ID: " + id));
        return AvaliacaoMapper.toDTO(domain);
    }

    /**
     * Atualiza uma avaliação existente com base no seu ID.
     * <p>
     * O método primeiro busca a avaliação existente e, se encontrada, aplica as
     * atualizações do DTO.
     * </p>
     *
     * @param id O ID da avaliação a ser atualizada.
     * @param dto O DTO contendo os novos dados da avaliação.
     * @return O {@link AvaliacaoDTO} da avaliação após a atualização.
     * @throws RecursoNaoEncontradoException Se nenhuma avaliação for encontrada com o ID fornecido.
     */
    public AvaliacaoDTO atualizar(Long id, AvaliacaoDTO dto) {
        var existente = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Avaliação não encontrada com o ID: " + id));

        // Note: Assumindo que 'existente.atualizarAvaliacao(novaAvaliacao)' é um método
        // da entidade de domínio que aplica as mudanças do novo objeto ao existente.
        var novaAvaliacao = AvaliacaoMapper.toDomain(dto);
        var avaliacaoAtualizada = existente.atualizarAvaliacao(novaAvaliacao);
        var salvo = repository.atualizar(avaliacaoAtualizada);
        return AvaliacaoMapper.toDTO(salvo);
    }

    /**
     * Deleta uma avaliação permanentemente do repositório.
     * <p>
     * Nota: A lógica de validação se o recurso existe ou não antes de deletar
     * deve ser tratada dentro do repositório ou camada de infraestrutura.
     * </p>
     *
     * @param id O ID da avaliação a ser deletada.
     */
    public void deletar(Long id) {
        repository.deletar(id);
    }
}
