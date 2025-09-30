package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.adapter.mapper.ServicoMapper;
import br.com.postech.agendamentobeleza.domain.vo.Servico;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementação do repositório de domínio {@link br.com.postech.agendamentobeleza.domain.repository.ServicoRepository}.
 * <p>
 * Esta classe atua como um adaptador (Adapter) na Arquitetura Hexagonal,
 * traduzindo operações do domínio (VOs) para a persistência (Entidades JPA)
 * e vice-versa, utilizando o {@link JpaServicoRepository}.
 */
@Component
@RequiredArgsConstructor
public class ServicoRepositoryImpl implements br.com.postech.agendamentobeleza.domain.repository.ServicoRepository {

    /**
     * Dependência para o repositório Jpa (infraestrutura), utilizado para operações diretas no banco de dados.
     */
    private final JpaServicoRepository jpaRepository;

    /**
     * Salva um novo serviço no banco de dados.
     * Realiza o mapeamento de {@link Servico} (VO de Domínio) para {@code ServicoEntity}
     * antes de persistir e mapeia o resultado de volta para {@link Servico}.
     *
     * @param servico O objeto de valor de domínio {@link Servico} a ser salvo.
     * @return O objeto {@link Servico} salvo e atualizado com o ID gerado.
     */
    @Override
    public Servico salvar(Servico servico) {
        var entity = ServicoMapper.toEntity(servico);
        var salvo = jpaRepository.save(entity);
        return ServicoMapper.toDomain(salvo);
    }

    /**
     * Busca um serviço pelo seu identificador.
     *
     * @param id O ID do serviço a ser buscado.
     * @return Um {@link Optional} contendo o {@link Servico} correspondente,
     * ou um {@link Optional} vazio se não for encontrado.
     */
    @Override
    public Optional<Servico> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(ServicoMapper::toDomain);
    }

    /**
     * Lista todos os serviços existentes no banco de dados.
     *
     * @return Uma {@link List} de todos os objetos {@link Servico}.
     */
    @Override
    public List<Servico> listarTodos() {
        return jpaRepository.findAll().stream()
                .map(ServicoMapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Remove um serviço do banco de dados pelo seu identificador.
     *
     * @param id O ID do serviço a ser deletado.
     */
    @Override
    public void deletar(Long id) {
        jpaRepository.deleteById(id);
    }

    /**
     * Atualiza um serviço existente no banco de dados.
     *
     * @param servico O objeto {@link Servico} com os dados atualizados (o ID deve estar presente).
     * @return O objeto {@link Servico} atualizado.
     * @throws RuntimeException Se o serviço com o ID fornecido não for encontrado para atualização.
     */
    @Override
    public Servico atualizar(Servico servico) {
        // Find existing entity, update its fields and save
        return jpaRepository.findById(servico.getId())
                .map(entity -> {
                    // Mapeia o VO de domínio para Entidade JPA
                    var updatedEntity = ServicoMapper.toEntity(servico);
                    // Garante que o ID do objeto mapeado seja o do objeto existente no banco
                    updatedEntity.setId(entity.getId());
                    var salvo = jpaRepository.save(updatedEntity);
                    // Mapeia de volta para VO de domínio
                    return ServicoMapper.toDomain(salvo);
                }).orElseThrow(() -> new RuntimeException("Serviço não encontrado para atualização")); // Pode ser uma exceção mais específica
    }
}
