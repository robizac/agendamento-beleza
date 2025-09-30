package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.EstabelecimentoDTO;
import br.com.postech.agendamentobeleza.domain.vo.Estabelecimento;
import br.com.postech.agendamentobeleza.domain.vo.HorarioFuncionamento;
import br.com.postech.agendamentobeleza.infrastructure.entity.EstabelecimentoEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes unitários responsável por verificar a integridade e
 * o comportamento de mapeamento da classe {@code EstabelecimentoMapper}.
 *
 * <p>Testa todas as conversões de dados entre:
 * <ul>
 * <li>{@link EstabelecimentoEntity} (Infraestrutura)</li>
 * <li>{@link Estabelecimento} (Domínio - Value Object)</li>
 * <li>{@link EstabelecimentoDTO} (Adaptador - Camada Externa)</li>
 * </ul>
 * E também verifica o tratamento de objetos nulos.</p>
 */
@DisplayName("Testes para a classe EstabelecimentoMapper")
class EstabelecimentoMapperTest {

    private final Long ID = 1L;
    private final String NOME = "Salão de Beleza Teste";
    private final String RUA = "Rua Teste";
    private final String CIDADE = "Cidade Teste";
    private final String ESTADO = "Estado Teste";
    private final String CEP = "12345-678";
    private final LocalTime HORARIO_ABERTURA = LocalTime.of(9, 0);
    private final LocalTime HORARIO_FECHAMENTO = LocalTime.of(18, 0);

    /**
     * Testa a conversão de um {@code EstabelecimentoEntity} para o {@code Estabelecimento} de Domínio.
     *
     * <p>Verifica se todos os campos, incluindo os horários de funcionamento mapeados
     * para o Value Object {@link HorarioFuncionamento}, são convertidos corretamente sem perda de dados.</p>
     */
    @Test
    @DisplayName("Deve converter EstabelecimentoEntity para Estabelecimento (Domain)")
    void deveConverterEntityParaDomain() {
        // Cenário: Uma Entidade persistida no banco
        EstabelecimentoEntity entity = new EstabelecimentoEntity(
                ID, NOME, RUA, CIDADE, ESTADO, CEP, HORARIO_ABERTURA, HORARIO_FECHAMENTO, Collections.emptyList());

        // Ação: Mapeamento para o objeto de Domínio
        Estabelecimento domain = EstabelecimentoMapper.toDomain(entity);

        // Verificação:
        assertNotNull(domain);
        assertEquals(ID, domain.getId());
        assertEquals(NOME, domain.getNome());
        assertEquals(RUA, domain.getRua());
        assertEquals(CIDADE, domain.getCidade());
        assertEquals(ESTADO, domain.getEstado());
        assertEquals(CEP, domain.getCep());
        // Acesso ao horário dentro do Value Object
        assertEquals(HORARIO_ABERTURA, domain.getHorarioAbertura().horario());
        assertEquals(HORARIO_FECHAMENTO, domain.getHorarioFechamento().horario());
        assertEquals(Collections.emptyList(), domain.getFotos());
    }

    /**
     * Testa a conversão de um {@code Estabelecimento} (Domínio) para o {@code EstabelecimentoDTO} (Adaptador).
     *
     * <p>Verifica se os dados são convertidos de volta para o DTO de exposição na API,
     * incluindo a extração do {@code LocalTime} do Value Object {@link HorarioFuncionamento}.</p>
     */
    @Test
    @DisplayName("Deve converter Estabelecimento (Domain) para EstabelecimentoDTO")
    void deveConverterDomainParaDTO() {
        // Cenário: Um objeto de Domínio após a lógica de negócio
        Estabelecimento domain = new Estabelecimento(
                ID, NOME, RUA, CIDADE, ESTADO, CEP, new HorarioFuncionamento(HORARIO_ABERTURA), new HorarioFuncionamento(HORARIO_FECHAMENTO), Collections.emptyList());

        // Ação: Mapeamento para o DTO de resposta
        EstabelecimentoDTO dto = EstabelecimentoMapper.toDTO(domain);

        // Verificação:
        assertNotNull(dto);
        assertEquals(ID, dto.id());
        assertEquals(NOME, dto.nome());
        assertEquals(RUA, dto.rua());
        assertEquals(CIDADE, dto.cidade());
        assertEquals(ESTADO, dto.estado());
        assertEquals(CEP, dto.cep());
        assertEquals(HORARIO_ABERTURA, dto.horarioAbertura());
        assertEquals(HORARIO_FECHAMENTO, dto.horarioFechamento());
        assertEquals(Collections.emptyList(), dto.fotos());
    }

    /**
     * Testa a conversão de um {@code EstabelecimentoDTO} recebido na requisição para o {@code Estabelecimento} de Domínio.
     *
     * <p>Verifica se os horários são corretamente encapsulados no Value Object {@link HorarioFuncionamento}
     * conforme a regra da camada de Domínio.</p>
     */
    @Test
    @DisplayName("Deve converter EstabelecimentoDTO para Estabelecimento (Domain)")
    void deveConverterDTOParaDomain() {
        // Cenário: Um DTO recebido via requisição REST
        EstabelecimentoDTO dto = new EstabelecimentoDTO(
                ID, NOME, RUA, CIDADE, ESTADO, CEP, HORARIO_ABERTURA, HORARIO_FECHAMENTO, Collections.emptyList());

        // Ação: Mapeamento para o objeto de Domínio
        Estabelecimento domain = EstabelecimentoMapper.toDomain(dto);

        // Verificação:
        assertNotNull(domain);
        assertEquals(ID, domain.getId());
        assertEquals(NOME, domain.getNome());
        assertEquals(RUA, domain.getRua());
        assertEquals(CIDADE, domain.getCidade());
        assertEquals(ESTADO, domain.getEstado());
        assertEquals(CEP, domain.getCep());
        assertEquals(HORARIO_ABERTURA, domain.getHorarioAbertura().horario());
        assertEquals(HORARIO_FECHAMENTO, domain.getHorarioFechamento().horario());
        assertEquals(Collections.emptyList(), domain.getFotos());
    }

    /**
     * Testa a conversão de um {@code Estabelecimento} (Domínio) para a {@code EstabelecimentoEntity} (Infraestrutura).
     *
     * <p>Este mapeamento é usado antes da persistência no banco de dados. Verifica se os horários
     * são corretamente desempacotados do Value Object para {@code LocalTime} na Entidade.</p>
     */
    @Test
    @DisplayName("Deve converter Estabelecimento (Domain) para EstabelecimentoEntity")
    void deveConverterDomainParaEntity() {
        // Cenário: Objeto de Domínio pronto para ser persistido
        Estabelecimento domain = new Estabelecimento(
                ID, NOME, RUA, CIDADE, ESTADO, CEP, new HorarioFuncionamento(HORARIO_ABERTURA), new HorarioFuncionamento(HORARIO_FECHAMENTO), Collections.emptyList());

        // Ação: Mapeamento para a Entidade JPA
        EstabelecimentoEntity entity = EstabelecimentoMapper.toEntity(domain);

        // Verificação:
        assertNotNull(entity);
        assertEquals(ID, entity.getId());
        assertEquals(NOME, entity.getNome());
        assertEquals(RUA, entity.getRua());
        assertEquals(CIDADE, entity.getCidade());
        assertEquals(ESTADO, entity.getEstado());
        assertEquals(CEP, entity.getCep());
        assertEquals(HORARIO_ABERTURA, entity.getHorarioAbertura());
        assertEquals(HORARIO_FECHAMENTO, entity.getHorarioFechamento());
        assertEquals(Collections.emptyList(), entity.getFotos());
    }

    /**
     * Testa se o mapeador retorna {@code null} quando recebe uma {@code EstabelecimentoEntity} nula.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter EstabelecimentoEntity nulo para Domínio")
    void deveRetornarNuloAoConverterEntityNulaParaDominio() {
        assertNull(EstabelecimentoMapper.toDomain((EstabelecimentoEntity) null));
    }

    /**
     * Testa se o mapeador retorna {@code null} quando recebe um {@code EstabelecimentoDTO} nulo.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter EstabelecimentoDTO nulo para Domínio")
    void deveRetornarNuloAoConverterDtoNuloParaDominio() {
        assertNull(EstabelecimentoMapper.toDomain((EstabelecimentoDTO) null));
    }

    /**
     * Testa se o mapeador retorna {@code null} quando recebe um {@code Estabelecimento} (Domínio) nulo para conversão em DTO.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Domínio nulo para DTO")
    void deveRetornarNuloAoConverterDominioNuloParaDTO() {
        assertNull(EstabelecimentoMapper.toDTO(null));
    }

    /**
     * Testa se o mapeador retorna {@code null} quando recebe um {@code Estabelecimento} (Domínio) nulo para conversão em Entidade.
     */
    @Test
    @DisplayName("Deve retornar nulo ao converter Domínio nulo para Entidade")
    void deveRetornarNuloAoConverterDominioNuloParaEntidade() {
        assertNull(EstabelecimentoMapper.toEntity(null));
    }
}
