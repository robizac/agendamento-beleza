package br.com.postech.agendamentobeleza.domain.repository;

import br.com.postech.agendamentobeleza.domain.vo.Avaliacao;
import java.util.List;
import java.util.Optional;

/**
 * Interface que define o contrato do repositório para a entidade {@link Avaliacao}.
 * <p>
 * Responsável por abstrair e gerenciar as operações de persistência (CRUD)
 * relacionadas às avaliações, permitindo que a camada de domínio manipule-as
 * sem conhecer os detalhes de implementação do banco de dados.
 * </p>
 */
public interface AvaliacaoRepository {

    /**
     * Persiste uma nova avaliação no repositório.
     * <p>
     * Se a avaliação não possuir ID, será criada uma nova. Se possuir ID,
     * o comportamento pode ser de criação ou atualização, dependendo da
     * implementação subjacente.
     * </p>
     *
     * @param avaliacao O objeto {@link Avaliacao} a ser persistido.
     * @return A avaliação persistida, que geralmente inclui o ID gerado.
     */
    Avaliacao salvar(Avaliacao avaliacao);

    /**
     * Lista todas as avaliações registradas para um determinado estabelecimento.
     *
     * @param estabelecimentoId O ID do estabelecimento para o qual as avaliações serão buscadas.
     * @return Uma {@link List} de objetos {@link Avaliacao} ou uma lista vazia se nenhuma for encontrada.
     */
    List<Avaliacao> listarPorEstabelecimento(Long estabelecimentoId);

    /**
     * Busca uma avaliação específica utilizando seu identificador único.
     *
     * @param id O ID da avaliação a ser buscada.
     * @return Um {@link Optional} contendo o objeto {@link Avaliacao} se encontrado, ou um {@code Optional} vazio caso contrário.
     */
    Optional<Avaliacao> buscarPorId(Long id);

    /**
     * Atualiza os dados de uma avaliação existente no repositório.
     * <p>
     * Requer que o campo ID da avaliação esteja preenchido.
     * </p>
     *
     * @param avaliacao O objeto {@link Avaliacao} com as informações a serem atualizadas.
     * @return A avaliação com os dados recém-atualizados.
     */
    Avaliacao atualizar(Avaliacao avaliacao);

    /**
     * Remove uma avaliação do repositório com base no seu identificador.
     *
     * @param id O ID da avaliação a ser deletada.
     */
    void deletar(Long id);
}
