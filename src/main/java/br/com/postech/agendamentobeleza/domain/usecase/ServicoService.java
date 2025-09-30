package br.com.postech.agendamentobeleza.domain.usecase;

import br.com.postech.agendamentobeleza.adapter.dto.ServicoDTO;
import br.com.postech.agendamentobeleza.adapter.mapper.ServicoMapper;
import br.com.postech.agendamentobeleza.domain.exception.RecursoNaoEncontradoException;
import br.com.postech.agendamentobeleza.domain.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço que implementa os casos de uso (use cases) para a gestão de
 * {@link br.com.postech.agendamentobeleza.domain.vo.Servico} (Serviços).
 * <p>
 * Esta classe é responsável por coordenar as operações de CRUD,
 * realizando as conversões entre DTO e Domínio e interagindo com o Repositório.
 */
@Service
@RequiredArgsConstructor
public class ServicoService {

    /**
     * O repositório de dados para operações de persistência de Serviço, injetado via Lombok.
     */
    private final ServicoRepository repository;

    /**
     * Cadastra um novo Serviço.
     * <p>
     * 1. Converte o DTO de entrada para o objeto de domínio.
     * 2. Salva o objeto de domínio no repositório.
     * 3. Converte o objeto salvo de volta para DTO para retorno.
     *
     * @param dto O DTO contendo os dados do serviço a ser cadastrado.
     * @return O DTO do Serviço cadastrado, contendo o ID gerado.
     */
    public ServicoDTO cadastrar(ServicoDTO dto) {
        var domain = ServicoMapper.toDomain(dto);
        var salvo = repository.salvar(domain);
        return ServicoMapper.toDTO(salvo, dto.estabelecimentoId());
    }

    /**
     * Lista todos os Serviços cadastrados no sistema.
     *
     * @return Uma lista de {@link ServicoDTO} representando todos os serviços.
     */
    public List<ServicoDTO> listarTodos() {
        return repository.listarTodos().stream()
                .map(servico -> ServicoMapper.toDTO(servico, servico.getEstabelecimentoId()))
                .collect(Collectors.toList());
    }

    /**
     * Busca um Serviço pelo seu ID.
     *
     * @param id O identificador único do Serviço.
     * @return O {@link ServicoDTO} correspondente ao ID.
     * @throws RecursoNaoEncontradoException Se nenhum serviço for encontrado com o ID fornecido.
     */
    public ServicoDTO buscarPorId(Long id) {
        var domain = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Serviço não encontrado"));
        return ServicoMapper.toDTO(domain, domain.getEstabelecimentoId());
    }

    /**
     * Atualiza os dados de um Serviço existente.
     * <p>
     * 1. Busca o serviço existente pelo ID.
     * 2. Aplica as alterações do DTO ao objeto de domínio existente.
     * 3. Persiste o objeto de domínio atualizado no repositório.
     *
     * @param id O ID do Serviço a ser atualizado.
     * @param dto O DTO contendo os novos dados do Serviço (nome, descrição, preço).
     * @return O {@link ServicoDTO} do Serviço após a atualização.
     * @throws RecursoNaoEncontradoException Se nenhum serviço for encontrado com o ID fornecido.
     */
    public ServicoDTO atualizar(Long id, ServicoDTO dto) {
        var existente = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Serviço não encontrado"));

        var domainAtualizado = existente.atualizar(dto.nome(), dto.descricao(), dto.preco());

        var salvo = repository.atualizar(domainAtualizado);
        return ServicoMapper.toDTO(salvo, dto.estabelecimentoId());
    }

    /**
     * Deleta um Serviço permanentemente da base de dados pelo seu ID.
     *
     * @param id O ID do Serviço a ser deletado.
     */
    public void deletar(Long id) {
        // Assume-se que o repositório lida com a verificação de existência ou a deleção silenciosa
        // Se a regra de negócio exigir que o recurso exista, uma busca prévia com orElseThrow seria adicionada aqui.
        repository.deletar(id);
    }
}
