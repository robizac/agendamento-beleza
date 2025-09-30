package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.adapter.mapper.AvaliacaoMapper;
import br.com.postech.agendamentobeleza.domain.vo.Avaliacao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementação do contrato de Repositório de Avaliações ({@code AvaliacaoRepository})
 * que utiliza o Spring Data JPA para comunicação com o banco de dados.
 *
 * <p>Esta classe atua como um <strong>Adapter</strong>, convertendo os Objetos de Valor (VO)
 * de domínio ({@code Avaliacao}) para Entidades de Persistência ({@code AvaliacaoEntity})
 * antes de interagir com o JPA, e vice-versa.</p>
 */
@Component
@RequiredArgsConstructor
public class AvaliacaoRepositoryImpl implements br.com.postech.agendamentobeleza.domain.repository.AvaliacaoRepository {

    /**
     * Interface do Spring Data JPA utilizada para acessar a camada de persistência.
     */
    private final JpaAvaliacaoRepository jpaRepository;

    /**
     * Salva ou atualiza uma avaliação no banco de dados.
     *
     * <p>Recebe um VO de domínio ({@code Avaliacao}), o mapeia para a Entidade,
     * persiste a entidade e retorna o VO de domínio atualizado.</p>
     *
     * @param avaliacao O objeto {@code Avaliacao} a ser persistido.
     * @return O objeto {@code Avaliacao} salvo, contendo o ID gerado.
     */
    @Override
    public Avaliacao salvar(Avaliacao avaliacao) {
        var entity = AvaliacaoMapper.toEntity(avaliacao);
        var salvo = jpaRepository.save(entity);
        return AvaliacaoMapper.toDomain(salvo);
    }

    /**
     * Lista todas as avaliações associadas a um estabelecimento específico.
     *
     * @param estabelecimentoId O ID do estabelecimento cujas avaliações devem ser buscadas.
     * @return Uma lista de VOs {@code Avaliacao}.
     */
    @Override
    public List<Avaliacao> listarPorEstabelecimento(Long estabelecimentoId) {
        return jpaRepository.findByEstabelecimentoId(estabelecimentoId).stream()
                .map(AvaliacaoMapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Busca uma avaliação pelo seu identificador único.
     *
     * @param id O ID da avaliação.
     * @return Um {@code Optional} contendo o VO {@code Avaliacao} se encontrado, ou vazio.
     */
    @Override
    public Optional<Avaliacao> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(AvaliacaoMapper::toDomain);
    }

    /**
     * Atualiza os campos de nota e comentário de uma avaliação existente.
     *
     * @param avaliacao O VO {@code Avaliacao} contendo o ID e os novos dados.
     * @return O VO {@code Avaliacao} atualizado.
     * @throws RuntimeException se a avaliação não for encontrada.
     */
    @Override
    public Avaliacao atualizar(Avaliacao avaliacao) {
        var entity = jpaRepository.findById(avaliacao.getId())
                .orElseThrow(() -> new RuntimeException("Avaliação não encontrada para atualização."));

        entity.setNota(avaliacao.getNota());
        entity.setComentario(avaliacao.getComentario());

        var salvo = jpaRepository.save(entity);
        return AvaliacaoMapper.toDomain(salvo);
    }

    /**
     * Deleta uma avaliação pelo seu identificador único.
     *
     * @param id O ID da avaliação a ser excluída.
     * @throws RuntimeException se a avaliação não for encontrada para exclusão.
     */
    @Override
    public void deletar(Long id) {
        if (!jpaRepository.existsById(id)) {
            throw new RuntimeException("Avaliação não encontrada para exclusão.");
        }
        jpaRepository.deleteById(id);
    }
}
