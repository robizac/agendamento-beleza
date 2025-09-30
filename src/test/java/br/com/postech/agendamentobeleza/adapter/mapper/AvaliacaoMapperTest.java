package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.AvaliacaoDTO;
import br.com.postech.agendamentobeleza.domain.vo.Avaliacao;
import br.com.postech.agendamentobeleza.infrastructure.entity.AvaliacaoEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes unitários para a classe utilitária {@code AvaliacaoMapper}.
 *
 * <p>Garante que a conversão de dados entre DTO, Domínio (VO) e Entidade (Entity)
 * ocorra de forma correta e segura, incluindo a manipulação de objetos nulos.</p>
 */
@DisplayName("Testes para a classe AvaliacaoMapper")
class AvaliacaoMapperTest {

    // Constantes utilizadas para popular os objetos de teste
    private final Long ID = 1L;
    private final Integer NOTA = 5;
    private final String COMENTARIO = "Ótimo serviço!";
    private final Long CLIENTE_ID = 10L;
    private final Long ESTABELECIMENTO_ID = 20L;

    /**
     * Testa a conversão de {@code AvaliacaoDTO} para o objeto de Domínio ({@code Avaliacao}).
     * Verifica se todos os campos são mapeados corretamente.
     */
    @Test
    @DisplayName("Deve converter de DTO para Domínio com sucesso")
    void deveConverterDeDtoParaDominioComSucesso() {
        AvaliacaoDTO dto = new AvaliacaoDTO(ID, NOTA, COMENTARIO, CLIENTE_ID, ESTABELECIMENTO_ID);
        Avaliacao domain = AvaliacaoMapper.toDomain(dto);

        assertNotNull(domain, "O objeto de domínio não deve ser nulo.");
        assertEquals(ID, domain.getId(), "O ID deve ser mapeado corretamente.");
        assertEquals(NOTA, domain.getNota(), "A nota deve ser mapeada corretamente.");
        assertEquals(COMENTARIO, domain.getComentario(), "O comentário deve ser mapeado corretamente.");
        assertEquals(CLIENTE_ID, domain.getClienteId(), "O ID do cliente deve ser mapeado corretamente.");
        assertEquals(ESTABELECIMENTO_ID, domain.getEstabelecimentoId(), "O ID do estabelecimento deve ser mapeado corretamente.");
    }

    /**
     * Testa a conversão do objeto de Domínio ({@code Avaliacao}) para {@code AvaliacaoDTO}.
     * Verifica se todos os campos são mapeados corretamente.
     */
    @Test
    @DisplayName("Deve converter de Domínio para DTO com sucesso")
    void deveConverterDeDominioParaDtoComSucesso() {
        Avaliacao domain = new Avaliacao(ID, NOTA, COMENTARIO, CLIENTE_ID, ESTABELECIMENTO_ID);
        AvaliacaoDTO dto = AvaliacaoMapper.toDTO(domain);

        assertNotNull(dto, "O DTO não deve ser nulo.");
        assertEquals(ID, dto.id(), "O ID deve ser mapeado corretamente.");
        assertEquals(NOTA, dto.nota(), "A nota deve ser mapeada corretamente.");
        assertEquals(COMENTARIO, dto.comentario(), "O comentário deve ser mapeado corretamente.");
        assertEquals(CLIENTE_ID, dto.clienteId(), "O ID do cliente deve ser mapeado corretamente.");
        assertEquals(ESTABELECIMENTO_ID, dto.estabelecimentoId(), "O ID do estabelecimento deve ser mapeado corretamente.");
    }

    /**
     * Testa a conversão de Entidade JPA ({@code AvaliacaoEntity}) para o objeto de Domínio ({@code Avaliacao}).
     * Verifica se todos os campos são mapeados corretamente.
     */
    @Test
    @DisplayName("Deve converter de Entidade para Domínio com sucesso")
    void deveConverterDeEntidadeParaDominioComSucesso() {
        AvaliacaoEntity entity = new AvaliacaoEntity(ID, NOTA, COMENTARIO, CLIENTE_ID, ESTABELECIMENTO_ID);
        Avaliacao domain = AvaliacaoMapper.toDomain(entity);

        assertNotNull(domain, "O objeto de domínio não deve ser nulo.");
        assertEquals(ID, domain.getId(), "O ID deve ser mapeado corretamente.");
        assertEquals(NOTA, domain.getNota(), "A nota deve ser mapeada corretamente.");
        assertEquals(COMENTARIO, domain.getComentario(), "O comentário deve ser mapeado corretamente.");
        assertEquals(CLIENTE_ID, domain.getClienteId(), "O ID do cliente deve ser mapeado corretamente.");
        assertEquals(ESTABELECIMENTO_ID, domain.getEstabelecimentoId(), "O ID do estabelecimento deve ser mapeado corretamente.");
    }

    /**
     * Testa a conversão do objeto de Domínio ({@code Avaliacao}) para Entidade JPA ({@code AvaliacaoEntity}).
     * Verifica se todos os campos são mapeados corretamente.
     */
    @Test
    @DisplayName("Deve converter de Domínio para Entidade com sucesso")
    void deveConverterDeDominioParaEntidadeComSucesso() {
        Avaliacao domain = new Avaliacao(ID, NOTA, COMENTARIO, CLIENTE_ID, ESTABELECIMENTO_ID);
        AvaliacaoEntity entity = AvaliacaoMapper.toEntity(domain);

        assertNotNull(entity, "A entidade não deve ser nula.");
        assertEquals(ID, entity.getId(), "O ID deve ser mapeado corretamente.");
        assertEquals(NOTA, entity.getNota(), "A nota deve ser mapeada corretamente.");
        assertEquals(COMENTARIO, entity.getComentario(), "O comentário deve ser mapeado corretamente.");
        assertEquals(CLIENTE_ID, entity.getClienteId(), "O ID do cliente deve ser mapeado corretamente.");
        assertEquals(ESTABELECIMENTO_ID, entity.getEstabelecimentoId(), "O ID do estabelecimento deve ser mapeado corretamente.");
    }

    /**
     * Testa se a conversão de um DTO nulo para Domínio retorna nulo, garantindo segurança (null-safety).
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter DTO nulo para Domínio")
    void deveRetornarNuloAoConverterDtoNuloParaDominio() {
        Avaliacao domain = AvaliacaoMapper.toDomain((AvaliacaoDTO) null);
        assertNull(domain, "A conversão de DTO nulo deve resultar em domínio nulo.");
    }

    /**
     * Testa se a conversão de um objeto de Domínio nulo para DTO retorna nulo.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Domínio nulo para DTO")
    void deveRetornarNuloAoConverterDominioNuloParaDto() {
        AvaliacaoDTO dto = AvaliacaoMapper.toDTO((Avaliacao) null);
        assertNull(dto, "A conversão de domínio nulo deve resultar em DTO nulo.");
    }

    /**
     * Testa se a conversão de uma Entidade nula para Domínio retorna nulo.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Entidade nula para Domínio")
    void deveRetornarNuloAoConverterEntidadeNulaParaDominio() {
        Avaliacao domain = AvaliacaoMapper.toDomain((AvaliacaoEntity) null);
        assertNull(domain, "A conversão de entidade nula deve resultar em domínio nulo.");
    }

    /**
     * Testa se a conversão de um objeto de Domínio nulo para Entidade retorna nulo.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Domínio nulo para Entidade")
    void deveRetornarNuloAoConverterDominioNuloParaEntidade() {
        AvaliacaoEntity entity = AvaliacaoMapper.toEntity((Avaliacao) null);
        assertNull(entity, "A conversão de domínio nulo deve resultar em entidade nula.");
    }
}
