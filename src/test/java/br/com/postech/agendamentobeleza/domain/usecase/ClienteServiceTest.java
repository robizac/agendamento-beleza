package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.ClienteCreationDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ClienteDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.ClienteMapper;
import br.com.postech.agendamentobeleza.domain.exception.ClienteNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.ClienteRepository;
import br.com.postech.agendamentobeleza.domain.vo.Cliente;
import br.com.postech.agendamentobeleza.domain.vo.Telefone;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Classe de testes unitários para {@code ClienteService}.
 * <p>
 * Utiliza o {@code MockitoExtension} para habilitar o uso das anotações {@code @Mock}
 * e {@code @InjectMocks}, garantindo que o serviço seja testado de forma isolada,
 * simulando as dependências externas (Repository e Mapper).
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes para a classe ClienteService")
class ClienteServiceTest {

    /**
     * Simula a dependência de infraestrutura (acesso a dados).
     */
    @Mock
    private ClienteRepository clienteRepository;

    /**
     * Instância do serviço a ser testado, com as dependências simuladas injetadas.
     */
    @InjectMocks
    private ClienteService service;

    private Cliente cliente;
    private ClienteDTO clienteDTO;
    private ClienteCreationDTO clienteCreationDTO;

    /**
     * Configuração inicial (setup) para cada teste, definindo objetos mock para o cenário.
     */
    @BeforeEach
    void setUp() {
        // Inicializa objetos de domínio e DTOs com dados válidos para uso nos testes
        this.cliente = new Cliente(1L, "João", "joao@email.com", new Telefone("11 98765-4321"));
        this.clienteDTO = new ClienteDTO(1L, "João", "joao@email.com", "11 98765-4321");
        this.clienteCreationDTO = new ClienteCreationDTO("João", "joao@email.com", "11 98765-4321");
    }

    /**
     * Testa o cenário de criação bem-sucedida de um cliente.
     * Deve verificar se o mapper foi usado corretamente e se o repositório foi chamado para salvar.
     */
    @Test
    @DisplayName("Deve criar um cliente com sucesso")
    void deveCriarClienteComSucesso() {
        // Usa MockedStatic para simular o comportamento do ClienteMapper (classe utilitária estática)
        try (MockedStatic<ClienteMapper> mockedMapper = mockStatic(ClienteMapper.class)) {
            // 1. Mock do Mapper: Simula a conversão de DTO de criação para Domínio
            mockedMapper.when(() -> ClienteMapper.toDomain(any(ClienteCreationDTO.class))).thenReturn(cliente);
            // 2. Mock do Repositório: Simula o salvamento e retorna o objeto de domínio salvo
            when(clienteRepository.salvar(any(Cliente.class))).thenReturn(cliente);
            // 3. Mock do Mapper: Simula a conversão de Domínio salvo para DTO de retorno
            mockedMapper.when(() -> ClienteMapper.toDTO(any(Cliente.class))).thenReturn(clienteDTO);

            // Ação
            ClienteDTO resultado = service.criarCliente(clienteCreationDTO);

            // Verificação
            assertNotNull(resultado);
            assertEquals(clienteDTO.id(), resultado.id());
            // Verifica se o repositório foi chamado UMA vez
            verify(clienteRepository, times(1)).salvar(any(Cliente.class));
            // Verifica se as chamadas estáticas do mapper ocorreram
            mockedMapper.verify(() -> ClienteMapper.toDomain(clienteCreationDTO), times(1));
            mockedMapper.verify(() -> ClienteMapper.toDTO(cliente), times(1));
        }
    }

    /**
     * Testa o cenário de listagem de todos os clientes.
     * Deve garantir que a lista retornada foi mapeada corretamente para DTOs.
     */
    @Test
    @DisplayName("Deve listar todos os clientes")
    void deveListarTodosClientesComSucesso() {
        try (MockedStatic<ClienteMapper> mockedMapper = mockStatic(ClienteMapper.class)) {
            // Mock do Repositório: Retorna uma lista com o cliente de teste
            when(clienteRepository.listarTodos()).thenReturn(List.of(cliente));
            // Mock do Mapper: Simula a conversão de cada objeto de Domínio para DTO
            mockedMapper.when(() -> ClienteMapper.toDTO(any(Cliente.class))).thenReturn(clienteDTO);

            // Ação
            List<ClienteDTO> listaDTO = service.listarClientes();

            // Verificação
            assertFalse(listaDTO.isEmpty());
            assertEquals(1, listaDTO.size());
            assertEquals(clienteDTO.id(), listaDTO.getFirst().id());
            verify(clienteRepository, times(1)).listarTodos();
            mockedMapper.verify(() -> ClienteMapper.toDTO(cliente), times(1));
        }
    }

    /**
     * Testa o cenário onde o repositório não tem clientes.
     * Deve retornar uma lista vazia, mas não nula.
     */
    @Test
    @DisplayName("Deve retornar uma lista vazia se não houver clientes")
    void deveRetornarListaVaziaSeNaoHouverClientes() {
        // Mock do Repositório: Retorna uma lista vazia
        when(clienteRepository.listarTodos()).thenReturn(Collections.emptyList());

        // Ação
        List<ClienteDTO> listaDTO = service.listarClientes();

        // Verificação
        assertTrue(listaDTO.isEmpty());
        verify(clienteRepository, times(1)).listarTodos();
    }

    /**
     * Testa a busca de um cliente por ID existente.
     */
    @Test
    @DisplayName("Deve buscar um cliente por ID")
    void deveBuscarClientePorIdComSucesso() {
        try (MockedStatic<ClienteMapper> mockedMapper = mockStatic(ClienteMapper.class)) {
            // Mock do Repositório: Retorna o cliente num Optional
            when(clienteRepository.buscarPorId(1L)).thenReturn(Optional.of(cliente));
            // Mock do Mapper: Simula a conversão para DTO
            mockedMapper.when(() -> ClienteMapper.toDTO(any(Cliente.class))).thenReturn(clienteDTO);

            // Ação
            ClienteDTO clienteEncontrado = service.obterClientePorId(1L);

            // Verificação
            assertNotNull(clienteEncontrado);
            assertEquals(clienteDTO.id(), clienteEncontrado.id());
            verify(clienteRepository, times(1)).buscarPorId(1L);
            mockedMapper.verify(() -> ClienteMapper.toDTO(cliente), times(1));
        }
    }

    /**
     * Testa a busca por um ID inexistente.
     * Deve lançar {@code ClienteNaoEncontradoException}.
     */
    @Test
    @DisplayName("Deve lançar exceção ao buscar cliente inexistente")
    void deveLancarExcecaoQuandoClienteNaoEncontrado() {
        // Mock do Repositório: Retorna Optional vazio
        when(clienteRepository.buscarPorId(99L)).thenReturn(Optional.empty());

        // Verificação
        assertThrows(ClienteNaoEncontradoException.class, () -> service.obterClientePorId(99L));
        verify(clienteRepository, times(1)).buscarPorId(99L);
    }

    /**
     * Testa o fluxo de atualização de um cliente.
     * Deve buscar o cliente existente, mesclar os dados, salvar e retornar o novo DTO.
     */
    @Test
    @DisplayName("Deve atualizar um cliente com sucesso")
    void deveAtualizarClienteComSucesso() {
        // Cenário de atualização
        ClienteDTO dtoAtualizado = new ClienteDTO(1L, "João Atualizado", "joao.atualizado@email.com", "11 99999-9999");
        Cliente clienteAtualizadoDomain = new Cliente(1L, "João Atualizado", "joao.atualizado@email.com", new Telefone("11 99999-9999"));

        try (MockedStatic<ClienteMapper> mockedMapper = mockStatic(ClienteMapper.class)) {
            // 1. Simula a busca do cliente existente
            when(clienteRepository.buscarPorId(1L)).thenReturn(Optional.of(cliente));
            // 2. Simula o Repositório retornando o objeto atualizado (após a lógica de merge do Service)
            when(clienteRepository.salvar(any(Cliente.class))).thenReturn(clienteAtualizadoDomain);
            // 3. Simula a conversão de volta para DTO
            mockedMapper.when(() -> ClienteMapper.toDTO(any(Cliente.class))).thenReturn(dtoAtualizado);
            // O mapeamento de DTO para Domain deve ser simulado para evitar NullPointerException se o Service o utilizar
            mockedMapper.when(() -> ClienteMapper.toDomain(any(ClienteDTO.class))).thenReturn(clienteAtualizadoDomain);


            // Ação
            ClienteDTO resultado = service.atualizarCliente(1L, dtoAtualizado);

            // Verificação
            assertNotNull(resultado);
            assertEquals("João Atualizado", resultado.nome());
            verify(clienteRepository, times(1)).buscarPorId(1L);
            verify(clienteRepository, times(1)).salvar(any(Cliente.class));
            mockedMapper.verify(() -> ClienteMapper.toDTO(clienteAtualizadoDomain), times(1));
        }
    }

    /**
     * Testa se a tentativa de atualizar um cliente inexistente lança a exceção correta.
     */
    @Test
    @DisplayName("Deve lançar exceção ao tentar atualizar um cliente inexistente")
    void deveLancarExcecaoAoAtualizarClienteInexistente() {
        ClienteDTO dtoAtualizado = new ClienteDTO(99L, "Inexistente", "inexistente@email.com", "11 99999-9999");
        // Mock do Repositório: Não encontra o cliente
        when(clienteRepository.buscarPorId(99L)).thenReturn(Optional.empty());

        // Verificação
        assertThrows(ClienteNaoEncontradoException.class, () -> service.atualizarCliente(99L, dtoAtualizado));
        verify(clienteRepository, times(1)).buscarPorId(99L);
        // Garante que o método salvar nunca foi chamado
        verify(clienteRepository, never()).salvar(any(Cliente.class));
    }

    /**
     * Testa a exclusão bem-sucedida de um cliente.
     */
    @Test
    @DisplayName("Deve deletar um cliente por ID")
    void deveDeletarClienteComSucesso() {
        // Mock do Repositório: Encontra o cliente
        when(clienteRepository.buscarPorId(1L)).thenReturn(Optional.of(cliente));
        // Mock do Repositório: Não faz nada ao chamar deletarPorId (comportamento de método void)
        doNothing().when(clienteRepository).deletar(1L);

        // Ação
        service.deletarCliente(1L);

        // Verificação: Garante que buscar e deletar foram chamados
        verify(clienteRepository, times(1)).buscarPorId(1L);
        verify(clienteRepository, times(1)).deletar(1L);
    }

    /**
     * Testa se a tentativa de excluir um cliente inexistente lança a exceção correta.
     */
    @Test
    @DisplayName("Deve lançar exceção ao tentar deletar um cliente inexistente")
    void deveLancarExcecaoAoTentarDeletarClienteInexistente() {
        // Mock do Repositório: Não encontra o cliente
        when(clienteRepository.buscarPorId(99L)).thenReturn(Optional.empty());

        // Verificação
        assertThrows(RecursoNaoEncontradoException.class, () -> service.deletarCliente(99L));
        verify(clienteRepository, times(1)).buscarPorId(99L);
        // Garante que o método deletar nunca foi chamado
        verify(clienteRepository, never()).deletar(anyLong());
    }
}
