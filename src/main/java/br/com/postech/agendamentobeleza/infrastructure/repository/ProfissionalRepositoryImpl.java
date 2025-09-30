package br.com.postech.agendamentobeleza.infrastructure.repository;

import br.com.postech.agendamentobeleza.adapter.mapper.ProfissionalMapper;
import br.com.postech.agendamentobeleza.domain.vo.Profissional;
import br.com.postech.agendamentobeleza.domain.repository.ProfissionalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementação do repositório de domínio {@link ProfissionalRepository}.
 * <p>
 * Atua como um Adapter, traduzindo as operações de domínio para a tecnologia de persistência
 * específica, que neste caso é o Spring Data JPA via {@link JpaProfissionalRepository}.
 * É responsável por realizar a conversão entre o Value Object de Domínio ({@link Profissional})
 * e a Entidade de Infraestrutura ({@link br.com.postech.agendamentobeleza.infrastructure.entity.ProfissionalEntity}).
 */
@Component
@RequiredArgsConstructor
public class ProfissionalRepositoryImpl implements ProfissionalRepository {

    /**
     * Repositório JPA que lida diretamente com as operações de banco de dados.
     * Injetado via construtor graças ao {@code @RequiredArgsConstructor}.
     */
    private final JpaProfissionalRepository jpaRepository;

    /**
     * Salva um novo profissional ou atualiza um existente no banco de dados.
     * <p>
     * O fluxo envolve:
     * 1. Converter o VO de domínio para a Entity JPA.
     * 2. Salvar a Entity usando o repositório JPA.
     * 3. Converter a Entity salva (com ID gerado/atualizado) de volta para o VO de domínio.
     *
     * @param profissional O VO de domínio do profissional a ser salvo/atualizado.
     * @return O VO de domínio do profissional persistido.
     */
    @Override
    public Profissional salvar(Profissional profissional) {
        var entity = ProfissionalMapper.toEntity(profissional);
        var salvo = jpaRepository.save(entity);
        return ProfissionalMapper.toDomain(salvo);
    }

    /**
     * Busca um profissional pelo seu identificador único.
     *
     * @param id O ID do profissional.
     * @return Um {@code Optional} contendo o VO de domínio do profissional, se encontrado.
     * Caso contrário, retorna um {@code Optional} vazio.
     */
    @Override
    public Optional<Profissional> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(ProfissionalMapper::toDomain);
    }

    /**
     * Lista todos os profissionais presentes no banco de dados.
     *
     * @return Uma lista de VOs de domínio de profissionais.
     */
    @Override
    public List<Profissional> listarTodos() {
        return jpaRepository.findAll().stream()
                .map(ProfissionalMapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Deleta um profissional pelo seu identificador único.
     *
     * @param id O ID do profissional a ser deletado.
     */
    @Override
    public void deletar(Long id) {
        jpaRepository.deleteById(id);
    }

    /**
     * Atualiza um profissional existente no banco de dados.
     * <p>
     * Nota: O método {@code save} do JpaRepository lida tanto com inserção quanto com
     * atualização, dependendo se a Entity possui um ID não nulo. Este método
     * está aqui para cumprir o contrato de domínio.
     *
     * @param profissional O VO de domínio do profissional com os dados atualizados.
     * @return O VO de domínio do profissional atualizado.
     */
    @Override
    public Profissional atualizar(Profissional profissional) {
        var entity = ProfissionalMapper.toEntity(profissional);
        var atualizado = jpaRepository.save(entity);
        return ProfissionalMapper.toDomain(atualizado);
    }
}
