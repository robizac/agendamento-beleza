package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.domain.vo.Cliente;
import br.com.postech.agendamentobeleza.domain.repository.ClienteRepository;
import br.com.postech.agendamentobeleza.adapter.mapper.ClienteMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementação concreta da Porta (Port) {@code ClienteRepository} definida na camada de Domínio.
 * <p>
 * Esta classe atua como um **Adaptador de Saída** na arquitetura Hexagonal, isolando o Domínio
 * dos detalhes técnicos da Infraestrutura (neste caso, Spring Data JPA).
 * <p>
 * Sua responsabilidade primária é:
 * 1. Implementar as operações CRUD de persistência.
 * 2. Gerenciar a conversão (mapeamento) entre o objeto de Domínio ({@code Cliente})
 * e a Entidade de Persistência ({@code ClienteEntity}).
 */
@Component
@RequiredArgsConstructor
public class ClienteRepositoryImpl implements ClienteRepository {

    /**
     * Injeção do repositório de persistência específico do JPA.
     */
    private final JpaClienteRepository jpaRepository;

    /**
     * Salva ou atualiza um Cliente no banco de dados.
     *
     * @param cliente O objeto de Domínio Cliente a ser persistido.
     * @return O objeto de Domínio Cliente salvo (com o ID gerado ou atualizado).
     */
    @Override
    public Cliente salvar(Cliente cliente) {
        // 1. Converte o objeto de Domínio para a Entidade de Infraestrutura (ClienteEntity)
        var clienteEntity = ClienteMapper.toEntity(cliente);
        // 2. Persiste a Entity usando o JPA
        var salvo = jpaRepository.save(clienteEntity);
        // 3. Converte a Entity persistida de volta para o objeto de Domínio
        return ClienteMapper.toDomain(salvo);
    }

    /**
     * Busca um Cliente pelo seu ID.
     *
     * @param id O ID do cliente.
     * @return Um Optional contendo o Cliente de Domínio, se encontrado.
     */
    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        // Utiliza o método 'map' do Optional para converter a Entity para Domínio (se presente)
        return jpaRepository.findById(id).map(ClienteMapper::toDomain);
    }

    /**
     * Lista todos os Clientes presentes no banco de dados.
     *
     * @return Uma lista de objetos de Domínio Cliente.
     */
    @Override
    public List<Cliente> listarTodos() {
        // Busca todas as Entities, mapeia cada uma para o objeto de Domínio e coleta em uma lista.
        return jpaRepository.findAll().stream()
                .map(ClienteMapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Remove um Cliente do banco de dados pelo seu ID.
     *
     * @param id O ID do cliente a ser deletado.
     */
    @Override
    public void deletar(Long id) {
        jpaRepository.deleteById(id);
    }
}
