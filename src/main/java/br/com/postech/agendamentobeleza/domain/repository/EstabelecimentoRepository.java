package br.com.postech.agendamentobeleza.domain.repository;

import br.com.postech.agendamentobeleza.domain.vo.Estabelecimento;
import java.util.List;
import java.util.Optional;

/**
 * Interface que define o contrato de persistência de dados (Repository) para
 * o Value Object de Domínio {@link Estabelecimento}.
 * Ela abstrai a camada de infraestrutura, permitindo que o domínio interaja com
 * o armazenamento de dados sem conhecer os detalhes da implementação (ex: banco de dados SQL, NoSQL).
 */
public interface EstabelecimentoRepository {

    /**
     * Salva ou atualiza um objeto {@link Estabelecimento} na fonte de dados.
     * Se o estabelecimento for novo (sem ID), ele será persistido. Se já possuir um ID,
     * ele será atualizado.
     *
     * @param estabelecimento O objeto de domínio a ser salvo ou atualizado.
     * @return O {@link Estabelecimento} persistido, com o ID preenchido (se foi uma nova inserção).
     */
    Estabelecimento salvar(Estabelecimento estabelecimento);

    /**
     * Busca um {@link Estabelecimento} na fonte de dados pelo seu identificador único.
     *
     * @param id O ID do estabelecimento a ser buscado.
     * @return Um {@link Optional} contendo o {@link Estabelecimento} se encontrado,
     * ou um {@link Optional#empty()} se não houver registro para o ID fornecido.
     */
    Optional<Estabelecimento> buscarPorId(Long id);

    /**
     * Lista todos os {@link Estabelecimento}s disponíveis na fonte de dados.
     *
     * @return Uma {@link List} contendo todos os estabelecimentos. Retorna uma lista vazia se não houver registros.
     */
    List<Estabelecimento> listarTodos();

    /**
     * Remove um {@link Estabelecimento} da fonte de dados usando seu identificador único.
     * A ausência do registro não deve gerar uma exceção.
     *
     * @param id O ID do estabelecimento a ser removido.
     */
    void deletar(Long id);
}
