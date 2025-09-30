package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.ClienteCreationDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ClienteDTO;
import br.com.postech.agendamentobeleza.domain.vo.Cliente;
import br.com.postech.agendamentobeleza.domain.vo.Telefone;
import br.com.postech.agendamentobeleza.infrastructure.entity.ClienteEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes unitários para a classe utilitária {@code ClienteMapper}.
 * <p>
 * O objetivo é garantir que todas as conversões entre DTOs (Data Transfer Objects),
 * Entidades de Infraestrutura (JPA) e Objetos de Domínio (Value Objects/Aggregates)
 * estejam corretas e preservando os dados no formato canônico (apenas dígitos) na camada de Domínio.
 */
@DisplayName("Testes para a classe ClienteMapper")
class ClienteMapperTest {

    // Números de telefone canônicos (apenas dígitos) usados como valores esperados nas asserções.
    private static final String CANONICAL_PHONE_1 = "11987654321";
    private static final String CANONICAL_PHONE_2 = "11999998888";

    // Números de telefone formatados (como podem ser recebidos ou enviados em DTO/Entity)
    private static final String FORMATTED_PHONE_1 = "(11) 98765-4321";
    private static final String FORMATTED_PHONE_2 = "(11) 99999-8888";


    /**
     * Testa a conversão de um DTO usado na criação (sem ID) para o objeto de Domínio.
     * O telefone do DTO (formatado) deve ser convertido para o número canônico no Domínio.
     */
    @Test
    @DisplayName("Deve converter ClienteCreationDTO para Cliente (Domain) com sucesso")
    void deveConverterCreationDTOParaDomain() {
        // Cenário: O DTO recebe o número formatado
        ClienteCreationDTO dto = new ClienteCreationDTO("Maria", "maria@email.com", FORMATTED_PHONE_2);

        // Ação
        Cliente domain = ClienteMapper.toDomain(dto);

        // Verificação
        assertNotNull(domain);
        assertNull(domain.getId());
        assertEquals(dto.nome(), domain.getNome());
        assertEquals(dto.email(), domain.getEmail());
        // CORRIGIDO: Espera-se que o Telefone VO armazene o número canônico (sem formatação)
        assertEquals(CANONICAL_PHONE_2, domain.getTelefone().getNumero());
    }

    /**
     * Testa a conversão de uma Entidade JPA (Infrastructure) para o objeto de Domínio.
     * O telefone da Entity (formatado/bruto) deve ser convertido para o número canônico no Domínio.
     */
    @Test
    @DisplayName("Deve converter ClienteEntity para Cliente (Domain) com sucesso")
    void deveConverterEntityParaDomain() {
        // Cenário: A Entity recebe o número formatado
        ClienteEntity entity = new ClienteEntity(1L, "João", "joao@email.com", FORMATTED_PHONE_1);

        // Ação
        Cliente domain = ClienteMapper.toDomain(entity);

        // Verificação
        assertNotNull(domain);
        assertEquals(entity.getId(), domain.getId());
        assertEquals(entity.getNome(), domain.getNome());
        assertEquals(entity.getEmail(), domain.getEmail());
        // CORRIGIDO: Espera-se que o Telefone VO armazene o número canônico (sem formatação)
        assertEquals(CANONICAL_PHONE_1, domain.getTelefone().getNumero());
    }

    /**
     * Testa a conversão de um DTO de Cliente (usado para retorno/atualização) para o objeto de Domínio.
     * O telefone do DTO (formatado) deve ser convertido para o número canônico no Domínio.
     */
    @Test
    @DisplayName("Deve converter ClienteDTO para Cliente (Domain) com sucesso")
    void deveConverterDTOParaDomain() {
        // Cenário: O DTO recebe o número formatado
        ClienteDTO dto = new ClienteDTO(1L, "Maria", "maria@email.com", FORMATTED_PHONE_2);

        // Ação
        Cliente domain = ClienteMapper.toDomain(dto);

        // Verificação
        assertNotNull(domain);
        assertEquals(dto.id(), domain.getId());
        assertEquals(dto.nome(), domain.getNome());
        assertEquals(dto.email(), domain.getEmail());
        // CORRIGIDO: Espera-se que o Telefone VO armazene o número canônico (sem formatação)
        assertEquals(CANONICAL_PHONE_2, domain.getTelefone().getNumero());
    }

    /**
     * Testa a conversão do objeto de Domínio para o DTO de Cliente (usado para retorno ao cliente HTTP).
     * Assume que o DTO de saída deve conter o número no formato canônico (o que está no VO).
     */
    @Test
    @DisplayName("Deve converter Cliente (Domain) para ClienteDTO com sucesso")
    void deveConverterDomainParaDTO() {
        // Cenário: O Telefone VO é criado com o formato, mas internamente usa o canônico.
        // O método getNumero() deve retornar o canônico.
        Cliente domain = new Cliente(1L, "João", "joao@email.com", new Telefone(FORMATTED_PHONE_1));

        // Ação
        ClienteDTO dto = ClienteMapper.toDTO(domain);

        // Verificação
        assertNotNull(dto);
        assertEquals(domain.getId(), dto.id());
        assertEquals(domain.getNome(), dto.nome());
        assertEquals(domain.getEmail(), dto.email());
        // CORRIGIDO: Espera-se que o DTO de saída contenha o número canônico retornado pelo VO
        assertEquals(CANONICAL_PHONE_1, dto.telefone());
    }

    /**
     * Testa a conversão do objeto de Domínio para a Entidade JPA (usada para persistência).
     * Assume que a Entity deve conter o número no formato canônico (o que está no VO).
     */
    @Test
    @DisplayName("Deve converter Cliente (Domain) para ClienteEntity com sucesso")
    void deveConverterDomainParaEntity() {
        // Cenário
        Cliente domain = new Cliente(1L, "João", "joao@email.com", new Telefone(FORMATTED_PHONE_1));

        // Ação
        ClienteEntity entity = ClienteMapper.toEntity(domain);

        // Verificação
        assertNotNull(entity);
        assertEquals(domain.getId(), entity.getId());
        assertEquals(domain.getNome(), entity.getNome());
        assertEquals(domain.getEmail(), entity.getEmail());
        // CORRIGIDO: Espera-se que a Entity contenha o número canônico retornado pelo VO
        assertEquals(CANONICAL_PHONE_1, entity.getTelefone());
    }

    /**
     * Testa se a função retorna {@code null} quando um DTO de criação nulo é passado.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter DTO de criação nulo para Domínio")
    void deveRetornarNuloAoConverterCreationDtoNuloParaDominio() {
        assertNull(ClienteMapper.toDomain((ClienteCreationDTO) null));
    }

    /**
     * Testa se a função retorna {@code null} quando um DTO nulo é passado.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter DTO nulo para Domínio")
    void deveRetornarNuloAoConverterDtoNuloParaDominio() {
        assertNull(ClienteMapper.toDomain((ClienteDTO) null));
    }

    /**
     * Testa se a função retorna {@code null} quando uma Entidade nula é passada.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Entidade nula para Domínio")
    void deveRetornarNuloAoConverterEntidadeNulaParaDominio() {
        assertNull(ClienteMapper.toDomain((ClienteEntity) null));
    }

    /**
     * Testa se a função retorna {@code null} quando um objeto de Domínio nulo é passado para conversão em DTO.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Domínio nulo para DTO")
    void deveRetornarNuloAoConverterDominioNuloParaDTO() {
        assertNull(ClienteMapper.toDTO(null));
    }

    /**
     * Testa se a função retorna {@code null} quando um objeto de Domínio nulo é passado para conversão em Entidade.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Domínio nulo para Entidade")
    void deveRetornarNuloAoConverterDominioNuloParaEntidade() {
        assertNull(ClienteMapper.toEntity(null));
    }

    /**
     * Testa a conversão de uma lista de entidades para uma lista de objetos de domínio.
     */
    @Test
    @DisplayName("Deve converter uma lista de entidades para uma lista de domínios com sucesso")
    void deveConverterListaDeEntidadesParaListaDeDominios() {
        // Cenário
        List<ClienteEntity> entities = List.of(
                new ClienteEntity(1L, "João", "joao@email.com", FORMATTED_PHONE_1),
                new ClienteEntity(2L, "Maria", "maria@email.com", FORMATTED_PHONE_2)
        );

        // Ação
        List<Cliente> domains = ClienteMapper.toDomainList(entities);

        // Verificação
        assertNotNull(domains);
        assertEquals(2, domains.size());
        assertEquals(entities.get(0).getNome(), domains.get(0).getNome());
        assertEquals(CANONICAL_PHONE_1, domains.get(0).getTelefone().getNumero());
        assertEquals(entities.get(1).getNome(), domains.get(1).getNome());
        assertEquals(CANONICAL_PHONE_2, domains.get(1).getTelefone().getNumero());
    }

    /**
     * Testa a conversão de uma lista de objetos de domínio para uma lista de DTOs.
     */
    @Test
    @DisplayName("Deve converter uma lista de domínios para uma lista de DTOs com sucesso")
    void deveConverterListaDeDominiosParaListaDeDTOs() {
        // Cenário
        List<Cliente> domains = List.of(
                new Cliente(1L, "João", "joao@email.com", new Telefone(FORMATTED_PHONE_1)),
                new Cliente(2L, "Maria", "maria@email.com", new Telefone(FORMATTED_PHONE_2))
        );

        // Ação
        List<ClienteDTO> dtos = ClienteMapper.toDTOList(domains);

        // Verificação
        assertNotNull(dtos);
        assertEquals(2, dtos.size());
        assertEquals(domains.get(0).getNome(), dtos.get(0).nome());
        assertEquals(CANONICAL_PHONE_1, dtos.get(0).telefone());
        assertEquals(domains.get(1).getNome(), dtos.get(1).nome());
        assertEquals(CANONICAL_PHONE_2, dtos.get(1).telefone());
    }

    /**
     * Testa se o método de conversão de lista de entidades retorna uma lista vazia,
     * em vez de {@code null}, quando recebe uma lista vazia.
     */
    @Test
    @DisplayName("Deve retornar uma lista vazia ao converter uma lista de entidades vazia")
    void deveRetornarListaVaziaAoConverterListaDeEntidadesVazia() {
        List<ClienteEntity> entities = Collections.emptyList();
        List<Cliente> domains = ClienteMapper.toDomainList(entities);
        assertNotNull(domains);
        assertTrue(domains.isEmpty());
    }

    /**
     * Testa se o método de conversão de lista de domínio retorna uma lista vazia,
     * em vez de {@code null}, quando recebe uma lista vazia.
     */
    @Test
    @DisplayName("Deve retornar uma lista vazia ao converter uma lista de domínios vazia")
    void deveRetornarListaVaziaAoConverterListaDeDominiosVazia() {
        List<Cliente> domains = Collections.emptyList();
        List<ClienteDTO> dtos = ClienteMapper.toDTOList(domains);
        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }
}
