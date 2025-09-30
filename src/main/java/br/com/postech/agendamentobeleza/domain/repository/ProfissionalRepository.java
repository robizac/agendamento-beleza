package br.com.postech.agendamentobeleza.domain.repository;

import br.com.postech.agendamentobeleza.domain.vo.Profissional;

import java.util.List;
import java.util.Optional;

/**
 * Interface de Repositório que define o contrato de persistência para o agregado
 * de Profissional. Esta interface pertence à camada de Domínio e é agnóstica à
 * tecnologia de banco de dados (Infraestrutura).
 */
public interface ProfissionalRepository {
    /**
     * Salva um novo Profissional ou atualiza um existente (operação de save/merge).
     *
     * @param profissional O objeto {@link Profissional} a ser salvo.
     * @return O objeto {@link Profissional} salvo, geralmente com o ID preenchido.
     */
    Profissional salvar(Profissional profissional);

    /**
     * Busca um Profissional pelo seu identificador único.
     *
     * @param id O ID do profissional a ser buscado.
     * @return Um {@link Optional} contendo o Profissional se encontrado, ou vazio se não existir.
     */
    Optional<Profissional> buscarPorId(Long id);

    /**
     * Lista todos os Profissionais cadastrados.
     *
     * @return Uma {@link List} de todos os objetos {@link Profissional}. Pode retornar uma lista vazia.
     */
    List<Profissional> listarTodos();

    /**
     * Remove um Profissional do repositório pelo seu identificador.
     *
     * @param id O ID do profissional a ser deletado.
     */
    void deletar(Long id);

    /**
     * Atualiza todas as informações de um Profissional existente.
     *
     * @param profissional O objeto {@link Profissional} com os dados atualizados.
     * @return O objeto {@link Profissional} atualizado.
     */
    Profissional atualizar(Profissional profissional);
}
