package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.ClienteCreationDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ClienteDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.ClienteMapper;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.vo.Cliente;
import br.com.postech.agendamentobeleza.domain.repository.ClienteRepository;
import br.com.postech.agendamentobeleza.domain.exception.ClienteNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.vo.Telefone;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço de Caso de Uso (Use Case) responsável por todas as operações de negócio
 * relacionadas à entidade Cliente.
 * <p>
 * Esta classe orquestra o fluxo de dados entre o Adapter de Entrada (Controllers/DTOs)
 * e o Port de Saída (ClienteRepository), aplicando as regras de domínio.
 */
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    /**
     * Cria um novo cliente no sistema.
     * O método recebe um DTO da camada Adapter, converte para o objeto de domínio,
     * persiste através do Repositório e retorna o cliente salvo como DTO.
     *
     * @param dto O DTO de criação do cliente (contém nome, email, telefone, etc.).
     * @return O ClienteDTO do cliente recém-criado, incluindo o ID gerado.
     */
    public ClienteDTO criarCliente(ClienteCreationDTO dto) {
        // The service receives a DTO and converts it to a domain object.
        var clienteDomain = ClienteMapper.toDomain(dto);

        // The repository saves the domain object and returns a saved domain object.
        var salvo = clienteRepository.salvar(clienteDomain);

        // The service converts the saved domain object back to a DTO.
        return ClienteMapper.toDTO(salvo);
    }

    /**
     * Lista todos os clientes cadastrados no sistema.
     *
     * @return Uma lista de ClienteDTOs.
     */
    public List<ClienteDTO> listarClientes() {
        // The repository returns a list of domain objects.
        return clienteRepository.listarTodos().stream()
                .map(ClienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Busca um cliente pelo seu ID e o retorna como DTO.
     *
     * @param id O ID único do cliente.
     * @return O ClienteDTO correspondente.
     * @throws ClienteNaoEncontradoException Se nenhum cliente for encontrado com o ID fornecido.
     */
    public ClienteDTO obterClientePorId(Long id) {
        Cliente cliente = clienteRepository.buscarPorId(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado com o ID: " + id));

        return ClienteMapper.toDTO(cliente);
    }

    /**
     * Atualiza as informações de um cliente existente.
     * O método carrega o cliente existente, aplica as atualizações (regra de negócio no objeto de domínio)
     * e persiste o resultado.
     *
     * @param id O ID do cliente a ser atualizado.
     * @param dto O DTO contendo as novas informações.
     * @return O ClienteDTO com os dados atualizados.
     * @throws ClienteNaoEncontradoException Se o cliente com o ID fornecido não for encontrado.
     */
    public ClienteDTO atualizarCliente(Long id, ClienteDTO dto) {
        Cliente clienteExistente = clienteRepository.buscarPorId(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado"));

        // Business logic lives in the domain object.
        var clienteAtualizado = clienteExistente.atualizar(
                dto.nome(),
                dto.email(),
                new Telefone(dto.telefone())
        );

        // The repository saves the updated domain object.
        var salvo = clienteRepository.salvar(clienteAtualizado);

        return ClienteMapper.toDTO(salvo);
    }

    /**
     * Deleta um cliente por ID.
     * Primeiro, verifica a existência do cliente para garantir que a exceção de "Não Encontrado"
     * seja lançada caso o recurso não exista.
     *
     * @param id O ID do cliente a ser deletado.
     * @throws RecursoNaoEncontradoException se o cliente não for encontrado (utilizada para consistência em operações de deleção).
     */
    public void deletarCliente(Long id) {
        // Verifica a existência do cliente. Se não existir, lança a exceção.
        clienteRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado com o ID: " + id));

        clienteRepository.deletar(id);
    }
}
