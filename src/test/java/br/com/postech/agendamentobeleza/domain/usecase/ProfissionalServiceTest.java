package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.EstabelecimentoDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ProfissionalDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ServicoDTO;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.ProfissionalRepository;
import br.com.postech.agendamentobeleza.domain.vo.Estabelecimento;
import br.com.postech.agendamentobeleza.domain.vo.Profissional;
import br.com.postech.agendamentobeleza.domain.vo.Servico;
import br.com.postech.agendamentobeleza.domain.vo.HorarioFuncionamento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Classe de testes unitários para {@link ProfissionalService}.
 * Testa a lógica de negócio e as interações com o {@link ProfissionalRepository},
 * garantindo o fluxo correto para as operações CRUD.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes para a classe ProfissionalService")
class ProfissionalServiceTest {

    @Mock
    private ProfissionalRepository repository;

    @InjectMocks
    private ProfissionalService service;

    private Profissional profissional;
    private ProfissionalDTO profissionalDTO;

    /**
     * Configuração inicial (setup) executada antes de cada teste.
     * Prepara os objetos de domínio (VOs) e de transferência (DTOs) necessários.
     */
    @BeforeEach
    void setUp() {
        // Objetos de Domínio e DTO para Estabelecimento
        HorarioFuncionamento horarioAbertura = new HorarioFuncionamento(LocalTime.of(8, 0));
        HorarioFuncionamento horarioFechamento = new HorarioFuncionamento(LocalTime.of(18, 0));
        Estabelecimento estabelecimento = new Estabelecimento(1L, "Salão Teste", "Rua A", "Cidade B", "Estado C", "12345-678", horarioAbertura, horarioFechamento, Collections.emptyList());
        EstabelecimentoDTO estabelecimentoDTO = new EstabelecimentoDTO(1L, "Salão Teste", "Rua A", "Cidade B", "Estado C", "12345-678", LocalTime.of(8, 0), LocalTime.of(18, 0), Collections.emptyList());

        // Objetos de Domínio e DTO para Serviço
        Servico servico = new Servico(1L, "Corte", "Descrição do Corte", 50.0, 1L);
        ServicoDTO servicoDTO = new ServicoDTO(1L, "Corte", "Descrição do Corte", 50.0, 1L);

        // Objetos de Domínio e DTO para Profissional
        this.profissional = new Profissional(1L, "Profissional A", estabelecimento, List.of(servico));
        this.profissionalDTO = new ProfissionalDTO(1L, "Profissional A", estabelecimentoDTO, List.of(servicoDTO));
    }

    /**
     * Testa a funcionalidade de cadastro.
     * Espera que o repositório seja chamado para salvar e que o DTO retornado contenha os dados corretos.
     */
    @Test
    @DisplayName("Deve cadastrar um profissional com sucesso")
    void deveCadastrarProfissionalComSucesso() {
        when(repository.salvar(any(Profissional.class))).thenReturn(profissional);
        ProfissionalDTO resultado = service.cadastrar(profissionalDTO);
        assertNotNull(resultado);
        assertEquals(profissionalDTO.nome(), resultado.nome());
        verify(repository, times(1)).salvar(any(Profissional.class));
    }

    /**
     * Testa a funcionalidade de listagem de todos.
     * Espera que o repositório retorne uma lista e o serviço a mapeie corretamente para DTOs.
     */
    @Test
    @DisplayName("Deve listar todos os profissionais")
    void deveListarTodosProfissionaisComSucesso() {
        when(repository.listarTodos()).thenReturn(List.of(profissional));
        List<ProfissionalDTO> resultado = service.listarTodos();
        assertFalse(resultado.isEmpty());
        assertEquals(1, resultado.size());
        verify(repository, times(1)).listarTodos();
    }

    /**
     * Testa a busca por ID de um profissional existente.
     * Espera que o repositório retorne o Optional com o profissional e o serviço o mapeie para DTO.
     */
    @Test
    @DisplayName("Deve buscar um profissional por ID")
    void deveBuscarProfissionalPorIdComSucesso() {
        when(repository.buscarPorId(1L)).thenReturn(Optional.of(profissional));
        ProfissionalDTO resultado = service.buscarPorId(1L);
        assertNotNull(resultado);
        assertEquals(profissionalDTO.id(), resultado.id());
        verify(repository, times(1)).buscarPorId(1L);
    }

    /**
     * Testa a busca por ID de um profissional inexistente.
     * Espera que o repositório retorne um Optional vazio e que o serviço lance {@link RecursoNaoEncontradoException}.
     */
    @Test
    @DisplayName("Deve lançar exceção ao buscar profissional inexistente")
    void deveLancarExcecaoQuandoProfissionalInexistente() {
        when(repository.buscarPorId(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class, () -> service.buscarPorId(99L));
        verify(repository, times(1)).buscarPorId(99L);
    }

    /**
     * Testa a funcionalidade de atualização de um profissional existente.
     * Verifica se os dados são atualizados e o repositório é chamado para salvar.
     */
    @Test
    @DisplayName("Deve atualizar um profissional com sucesso")
    void deveAtualizarProfissionalComSucesso() {
        String novoNome = "Profissional B";
        ProfissionalDTO dtoAtualizado = new ProfissionalDTO(1L, novoNome, profissionalDTO.estabelecimento(), profissionalDTO.servicos());

        when(repository.buscarPorId(1L)).thenReturn(Optional.of(profissional));

        Profissional profissionalAtualizado = new Profissional(1L, novoNome, profissional.getEstabelecimento(), profissional.getServicos());

        when(repository.salvar(any(Profissional.class))).thenReturn(profissionalAtualizado);

        ProfissionalDTO resultado = service.atualizar(1L, dtoAtualizado);

        assertNotNull(resultado);
        assertEquals(novoNome, resultado.nome());

        verify(repository, times(1)).buscarPorId(1L);
        // O método 'salvar' é chamado para persistir as alterações
        verify(repository, times(1)).salvar(any(Profissional.class));
    }

    /**
     * Testa a funcionalidade de exclusão.
     * Espera que o repositório seja chamado para deletar o profissional pelo ID.
     */
    @Test
    @DisplayName("Deve deletar um profissional por ID")
    void deveDeletarProfissionalPorIdComSucesso() {
        // Note: O serviço não precisa verificar a existência para deleção, a menos que exija retorno.
        // O teste se concentra em garantir que a chamada ao repositório ocorra.
        doNothing().when(repository).deletar(1L);
        service.deletar(1L);
        verify(repository, times(1)).deletar(1L);
    }
}
