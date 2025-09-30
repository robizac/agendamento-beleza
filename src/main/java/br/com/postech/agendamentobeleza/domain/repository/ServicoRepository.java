package br.com.postech.agendamentobeleza.domain.repository;

import br.com.postech.agendamentobeleza.domain.vo.Servico;

import java.util.List;
import java.util.Optional;

/**
 * Interface que define o contrato do Repositório de Serviços.
 * Esta camada de abstração segue o padrão Repository e é responsável por gerenciar
 * a persistência e recuperação de objetos de domínio {@link Servico}, isolando
 * a lógica de negócio dos detalhes da infraestrutura de banco de dados.
 */
public interface ServicoRepository {

    /**
     * Salva um novo Serviço na base de dados.
     * Este método é utilizado tanto para criação quanto para salvamento de um novo domínio.
     *
     * @param servico O objeto {@link Servico} a ser persistido.
     * @return O objeto {@link Servico} salvo, que inclui o ID gerado pela persistência.
     */
    Servico salvar(Servico servico);

    /**
     * Busca um Serviço pelo seu identificador único.
     *
     * @param id O ID do Serviço a ser buscado.
     * @return Um {@link Optional} contendo o objeto {@link Servico} se encontrado,
     * ou um {@link Optional#empty()} caso o ID não corresponda a nenhum registro.
     */
    Optional<Servico> buscarPorId(Long id);

    /**
     * Lista todos os Serviços existentes.
     *
     * @return Uma {@link List} de objetos {@link Servico}. Retorna uma lista vazia se não houver registros.
     */
    List<Servico> listarTodos();

    /**
     * Deleta um Serviço da base de dados pelo seu identificador.
     * A implementação deve garantir que a operação seja efetuada ou lançar uma exceção apropriada.
     *
     * @param id O ID do Serviço a ser deletado.
     */
    void deletar(Long id);

    /**
     * Atualiza um Serviço existente na base de dados.
     * Este método requer que o ID do {@link Servico} esteja preenchido para identificar
     * qual registro deve ser modificado.
     *
     * @param servico O objeto {@link Servico} com os dados atualizados.
     * @return O objeto {@link Servico} que foi atualizado.
     */
    Servico atualizar(Servico servico);
}
