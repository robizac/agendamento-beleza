package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.adapter.mapper.EstabelecimentoMapper;
import br.com.postech.agendamentobeleza.domain.vo.Estabelecimento;
import br.com.postech.agendamentobeleza.domain.repository.EstabelecimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementação concreta da interface de domínio {@link EstabelecimentoRepository}.
 *
 * <p>Esta classe reside na camada de Infraestrutura e atua como um adaptador,
 * convertendo os objetos de domínio ({@link Estabelecimento} VO) para entidades JPA
 * ({@code EstabelecimentoEntity}) antes da persistência e vice-versa após a recuperação.</p>
 *
 * <p>Utiliza o {@link JpaEstabelecimentoRepository} para realizar as operações de CRUD
 * e o {@link EstabelecimentoMapper} para orquestrar as conversões de tipos.</p>
 */
@Component
@RequiredArgsConstructor
public class EstabelecimentoRepositoryImpl implements EstabelecimentoRepository {

    /**
     * Repositório JPA real, responsável por interagir diretamente com o banco de dados.
     * Injetado via Lombok ({@code RequiredArgsConstructor}).
     */
    private final JpaEstabelecimentoRepository jpaRepository;

    /**
     * Salva ou atualiza um {@link Estabelecimento} no banco de dados.
     *
     * @param estabelecimento O objeto de domínio a ser persistido.
     * @return O objeto de domínio recém-persistido ou atualizado, contendo o ID se for um novo registro.
     */
    @Override
    public Estabelecimento salvar(Estabelecimento estabelecimento) {
        // Converte o VO de domínio para a Entidade JPA
        var estabelecimentoEntity = EstabelecimentoMapper.toEntity(estabelecimento);
        // Persiste a entidade
        var salvo = jpaRepository.save(estabelecimentoEntity);
        // Converte a Entidade salva de volta para o VO de domínio
        return EstabelecimentoMapper.toDomain(salvo);
    }

    /**
     * Busca um estabelecimento pelo seu ID.
     *
     * @param id O ID do estabelecimento a ser buscado.
     * @return Um {@code Optional} contendo o {@link Estabelecimento} se encontrado, ou vazio caso contrário.
     */
    @Override
    public Optional<Estabelecimento> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(EstabelecimentoMapper::toDomain);
    }

    /**
     * Lista todos os estabelecimentos presentes no banco de dados.
     *
     * @return Uma {@code List} de {@link Estabelecimento}.
     */
    @Override
    public List<Estabelecimento> listarTodos() {
        return jpaRepository.findAll().stream()
                .map(EstabelecimentoMapper::toDomain) // Converte cada Entity para Domain VO
                .collect(Collectors.toList());
    }

    /**
     * Deleta um estabelecimento pelo seu ID.
     *
     * @param id O ID do estabelecimento a ser deletado.
     */
    @Override
    public void deletar(Long id) {
        jpaRepository.deleteById(id);
    }
}
