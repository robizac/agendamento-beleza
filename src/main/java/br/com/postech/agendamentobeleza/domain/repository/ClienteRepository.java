package br.com.postech.agendamentobeleza.domain.repository;

import br.com.postech.agendamentobeleza.domain.vo.Cliente;
import java.util.List;
import java.util.Optional;

/**
 * Interface que define o contrato (Port) de persistência de dados para o objeto de valor {@link Cliente}.
 * <p>
 * Esta interface pertence à camada de Domínio e não deve conter dependências de tecnologias de
 * infraestrutura (como JPA, Spring Data, etc.), garantindo que a lógica de negócio permaneça
 * isolada e testável. A implementação desta interface (Adapter) deve residir na camada de Infraestrutura.
 */
public interface ClienteRepository {

    /**
     * Persiste um novo Cliente ou atualiza um cliente existente.
     * Após a persistência, o objeto {@link Cliente} retornado deve conter o ID gerado pelo sistema
     * de persistência (no caso de uma nova criação).
     *
     * @param cliente O objeto Cliente a ser salvo ou atualizado.
     * @return O Cliente salvo, com o ID preenchido.
     */
    Cliente salvar(Cliente cliente);

    /**
     * Busca um Cliente pelo seu identificador único.
     *
     * @param id O identificador único do cliente.
     * @return Um {@code Optional} contendo o Cliente se encontrado, ou vazio caso o ID não exista.
     */
    Optional<Cliente> buscarPorId(Long id);

    /**
     * Retorna todos os clientes registrados no repositório.
     *
     * @return Uma lista de todos os objetos de domínio Cliente.
     */
    List<Cliente> listarTodos();

    /**
     * Remove um Cliente do repositório pelo seu identificador.
     *
     * @param id O identificador do cliente a ser deletado.
     */
    void deletar(Long id);
}
