package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.ProfissionalDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.ProfissionalMapper;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.ProfissionalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço de Caso de Uso (Use Case) responsável por todas as operações de negócio
 * relacionadas à entidade {@link ProfissionalDTO}.
 * Este serviço coordena o mapeamento entre DTOs e Domain Objects e interage com o Repositório.
 */
@Service
@RequiredArgsConstructor
public class ProfissionalService {

    private final ProfissionalRepository repository;

    /**
     * Cadastra um novo Profissional no sistema.
     *
     * @param dto O DTO contendo os dados do novo profissional.
     * @return O DTO do profissional cadastrado, incluindo o ID gerado.
     */
    public ProfissionalDTO cadastrar(ProfissionalDTO dto) {
        var domain = ProfissionalMapper.toDomain(dto);
        var salvo = repository.salvar(domain);
        return ProfissionalMapper.toDTO(salvo);
    }

    /**
     * Lista todos os Profissionais cadastrados no sistema.
     *
     * @return Uma lista de DTOs de Profissionais.
     */
    public List<ProfissionalDTO> listarTodos() {
        return repository.listarTodos().stream()
                .map(ProfissionalMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Busca um Profissional pelo seu identificador único.
     *
     * @param id O ID do profissional a ser buscado.
     * @return O DTO do profissional encontrado.
     * @throws RecursoNaoEncontradoException Se nenhum profissional for encontrado com o ID fornecido.
     */
    public ProfissionalDTO buscarPorId(Long id) {
        var domain = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Profissional não encontrado com o ID: " + id));
        return ProfissionalMapper.toDTO(domain);
    }

    /**
     * Atualiza os dados de um Profissional existente.
     *
     * @param id O ID do profissional a ser atualizado.
     * @param dto O DTO contendo os novos dados do profissional.
     * @return O DTO do profissional atualizado.
     * @throws RecursoNaoEncontradoException Se o profissional com o ID fornecido não for encontrado.
     */
    public ProfissionalDTO atualizar(Long id, ProfissionalDTO dto) {
        // 1. Verifica se o recurso existe
        var existente = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Profissional não encontrado"));

        // 2. Cria o domínio atualizado (a lógica de atualização está no domínio)
        var domainAtualizado = existente.atualizar(
                dto.nome(),
                ProfissionalMapper.toDomain(dto).getEstabelecimento(),
                ProfissionalMapper.toDomain(dto).getServicos()
        );

        // 3. Persiste e retorna o DTO
        var salvo = repository.salvar(domainAtualizado);
        return ProfissionalMapper.toDTO(salvo);
    }

    /**
     * Deleta um Profissional pelo seu identificador único.
     *
     * @param id O ID do profissional a ser deletado.
     * <p>
     * Nota: A deleção neste ponto assume que o repository.deletar
     * não lança exceção se o ID não for encontrado, o que é um padrão comum.
     * Caso contrário, uma checagem de existência seria necessária.
     */
    public void deletar(Long id) {
        repository.deletar(id);
    }
}
