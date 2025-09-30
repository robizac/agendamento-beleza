package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.ServicoDTO;
import br.com.postech.agendamentobeleza.domain.vo.Servico;
import br.com.postech.agendamentobeleza.infrastructure.entity.EstabelecimentoEntity;
import br.com.postech.agendamentobeleza.infrastructure.entity.ServicoEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes unitários para {@link ServicoMapper}.
 * <p>
 * Esta classe garante que as regras de conversão entre os diferentes
 * modelos de dados (DTO, Domínio/VO, e Entidade) estão corretas,
 * sendo um componente fundamental na camada de Adaptador (Adapter)
 * da Arquitetura Hexagonal.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes para a classe ServicoMapper")
class ServicoMapperTest {

    private static final Long ID = 1L;
    private static final Long ESTABELECIMENTO_ID = 2L;
    private static final String NOME = "Corte Unissex";
    private static final String DESCRICAO = "Corte de cabelo unissex";
    private static final Double PRECO = 50.0;

    private ServicoDTO servicoDTO;
    private Servico servicoDomain;
    private ServicoEntity servicoEntity;

    /**
     * Configura o ambiente de teste inicializando os objetos de DTO, Domínio e Entidade
     * com dados consistentes antes de cada teste.
     */
    @BeforeEach
    void setUp() {
        // Inicializando a EstabelecimentoEntity (necessária para a ServicoEntity)
        EstabelecimentoEntity estabelecimentoEntity = new EstabelecimentoEntity(
                ESTABELECIMENTO_ID,
                "Nome Estabelecimento",
                "Rua Exemplo",
                "Cidade Exemplo",
                "Estado Exemplo",
                "12345-678",
                LocalTime.of(9, 0),
                LocalTime.of(18, 0),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList()
        );

        servicoDTO = new ServicoDTO(ID, NOME, DESCRICAO, PRECO, ESTABELECIMENTO_ID);
        servicoDomain = new Servico(ID, NOME, DESCRICAO, PRECO, ESTABELECIMENTO_ID);
        servicoEntity = new ServicoEntity(ID, NOME, DESCRICAO, PRECO, estabelecimentoEntity);
    }

    /**
     * Testa a conversão de {@link ServicoDTO} para {@link Servico} (VO de Domínio).
     * Verifica se todos os campos foram mapeados corretamente.
     */
    @Test
    @DisplayName("Deve converter ServicoDTO para Domínio")
    void deveConverterDtoParaDominio() {
        Servico domain = ServicoMapper.toDomain(servicoDTO);

        assertNotNull(domain);
        assertEquals(ID, domain.getId());
        assertEquals(NOME, domain.getNome());
        assertEquals(DESCRICAO, domain.getDescricao());
        assertEquals(PRECO, domain.getPreco());
        assertEquals(ESTABELECIMENTO_ID, domain.getEstabelecimentoId());
    }

    /**
     * Testa a conversão de {@link ServicoEntity} para {@link Servico} (VO de Domínio)
     * quando o relacionamento com Estabelecimento está presente.
     */
    @Test
    @DisplayName("Deve converter ServicoEntity para Domínio com estabelecimento não nulo")
    void deveConverterEntityParaDominio() {
        Servico domain = ServicoMapper.toDomain(servicoEntity);

        assertNotNull(domain);
        assertEquals(ID, domain.getId());
        assertEquals(NOME, domain.getNome());
        assertEquals(DESCRICAO, domain.getDescricao());
        assertEquals(PRECO, domain.getPreco());
        assertEquals(ESTABELECIMENTO_ID, domain.getEstabelecimentoId());
    }

    /**
     * Testa a conversão de {@link ServicoEntity} para {@link Servico} (VO de Domínio)
     * quando o relacionamento com Estabelecimento é nulo.
     * Deve garantir que o ID do Estabelecimento no domínio também seja nulo.
     */
    @Test
    @DisplayName("Deve converter ServicoEntity para Domínio com estabelecimento nulo")
    void deveConverterEntityParaDominioComEstabelecimentoNulo() {
        ServicoEntity entityComEstabelecimentoNulo = new ServicoEntity();
        entityComEstabelecimentoNulo.setId(ID);
        entityComEstabelecimentoNulo.setNome(NOME);
        entityComEstabelecimentoNulo.setDescricao(DESCRICAO);
        entityComEstabelecimentoNulo.setPreco(PRECO);
        entityComEstabelecimentoNulo.setEstabelecimento(null);

        Servico domain = ServicoMapper.toDomain(entityComEstabelecimentoNulo);

        assertNotNull(domain);
        assertEquals(ID, domain.getId());
        assertEquals(NOME, domain.getNome());
        assertEquals(DESCRICAO, domain.getDescricao());
        assertEquals(PRECO, domain.getPreco());
        assertNull(domain.getEstabelecimentoId());
    }

    /**
     * Testa a conversão de {@link Servico} (VO de Domínio) para {@link ServicoDTO}.
     */
    @Test
    @DisplayName("Deve converter Domínio para DTO")
    void deveConverterDominioParaDto() {
        ServicoDTO dto = ServicoMapper.toDTO(servicoDomain, ESTABELECIMENTO_ID);

        assertNotNull(dto);
        assertEquals(ID, dto.id());
        assertEquals(NOME, dto.nome());
        assertEquals(DESCRICAO, dto.descricao());
        assertEquals(PRECO, dto.preco());
        assertEquals(ESTABELECIMENTO_ID, dto.estabelecimentoId());
    }

    /**
     * Testa a conversão de {@link Servico} (VO de Domínio) para {@link ServicoEntity}.
     * O campo Estabelecimento (Entity) deve ser nulo, pois ele é setado
     * posteriormente na camada de serviço ou repositório.
     */
    @Test
    @DisplayName("Deve converter Domínio para Entidade")
    void deveConverterDominioParaEntity() {
        ServicoEntity entity = ServicoMapper.toEntity(servicoDomain);

        assertNotNull(entity);
        assertEquals(ID, entity.getId());
        assertEquals(NOME, entity.getNome());
        assertEquals(DESCRICAO, entity.getDescricao());
        assertEquals(PRECO, entity.getPreco());
        assertNull(entity.getEstabelecimento());
    }

    // --- Testes de Nulos ---

    /**
     * Testa o comportamento de retorno nulo ao tentar mapear um DTO nulo.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter DTO nulo")
    void deveRetornarNuloQuandoConverterDtoNulo() {
        assertNull(ServicoMapper.toDomain((ServicoDTO) null));
    }

    /**
     * Testa o comportamento de retorno nulo ao tentar mapear uma Entidade nula.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Entidade nula")
    void deveRetornarNuloQuandoConverterEntityNula() {
        assertNull(ServicoMapper.toDomain((ServicoEntity) null));
    }

    /**
     * Testa o comportamento de retorno nulo ao tentar mapear um objeto de Domínio nulo para DTO.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Domínio nulo para DTO")
    void deveRetornarNuloQuandoConverterDominioNuloParaDto() {
        assertNull(ServicoMapper.toDTO(null, null));
    }

    /**
     * Testa o comportamento de retorno nulo ao tentar mapear um objeto de Domínio nulo para Entidade.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Domínio nulo para Entidade")
    void deveRetornarNuloQuandoConverterDominioNuloParaEntity() {
        assertNull(ServicoMapper.toEntity(null));
    }

    /**
     * Testa se a classe de utilidade {@link ServicoMapper} lança uma exceção
     * ao tentar ser instanciada, garantindo que seja usada apenas estaticamente.
     * <p>
     * Este teste usa Reflection para acessar o construtor privado, contornando a
     * restrição de visibilidade do compilador.
     */
    @Test
    @DisplayName("Deve lançar exceção ao tentar instanciar a classe utilitária")
    void deveLancarExcecaoAoInstanciar() {
        // A expressão lambda encapsula a lógica de reflexão
        assertThrows(UnsupportedOperationException.class, () -> {
            // 1. Obtém o construtor privado
            java.lang.reflect.Constructor<ServicoMapper> constructor = ServicoMapper.class.getDeclaredConstructor();
            // 2. Torna-o acessível
            constructor.setAccessible(true);
            try {
                // 3. Invoca o construtor, que deve lançar UnsupportedOperationException
                constructor.newInstance();
            } catch (java.lang.reflect.InvocationTargetException e) {
                // InvocationTargetException é lançada se o construtor interno falhar.
                // Relançamos a causa (que é o UnsupportedOperationException) para que o assertThrows a intercepte.
                throw e.getTargetException();
            }
        });
    }
}
