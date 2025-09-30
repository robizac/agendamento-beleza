package br.com.postech.agendamentobeleza.adapter.mapper;

import br.com.postech.agendamentobeleza.adapter.dto.ClienteCreationDTO;
import br.com.postech.agendamentobeleza.adapter.dto.ClienteDTO;
import br.com.postech.agendamentobeleza.domain.vo.Cliente;
import br.com.postech.agendamentobeleza.domain.vo.Telefone;
import br.com.postech.agendamentobeleza.infrastructure.entity.ClienteEntity;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe utilitária responsável por realizar o mapeamento (conversão) de objetos
 * entre as camadas do sistema: DTOs (adapter), Domain Objects (domain) e Entities (infrastructure).
 * Garante a correta transformação dos dados e a criação de Value Objects como Telefone.
 */
public class ClienteMapper {

    private ClienteMapper() {
        throw new UnsupportedOperationException("Classe utilitária não pode ser instanciada");
    }

    /**
     * Converte um ClienteEntity da camada de infraestrutura para um objeto Cliente de domínio.
     * Inclui a conversão da String de telefone para o Value Object Telefone.
     *
     * @param entity A entidade de cliente a ser convertida.
     * @return O objeto de domínio Cliente, ou null se a entidade for nula.
     */
    public static Cliente toDomain(ClienteEntity entity) {
        if (entity == null) return null;
        return new Cliente(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
                new Telefone(entity.getTelefone())
        );
    }

    /**
     * Converte um ClienteDTO da camada de adaptação (DTO completo com ID) para um objeto Cliente de domínio.
     *
     * @param dto O DTO de cliente a ser convertido.
     * @return O objeto de domínio Cliente, ou null se o DTO for nulo.
     */
    public static Cliente toDomain(ClienteDTO dto) {
        if (dto == null) return null;
        return new Cliente(
                dto.id(),
                dto.nome(),
                dto.email(),
                new Telefone(dto.telefone())
        );
    }

    /**
     * Converte um ClienteCreationDTO (DTO de criação, sem ID) para um objeto Cliente de domínio.
     * O ID do objeto de domínio resultante é definido como nulo.
     *
     * @param dto O DTO de criação de cliente a ser convertido.
     * @return O objeto de domínio Cliente, ou null se o DTO for nulo.
     */
    public static Cliente toDomain(ClienteCreationDTO dto) {
        if (dto == null) return null;
        return new Cliente(
                null, // O ID é nulo, pois será gerado pelo banco de dados
                dto.nome(),
                dto.email(),
                new Telefone(dto.telefone())
        );
    }

    /**
     * Converte um objeto Cliente de domínio para o ClienteDTO (DTO de resposta completo).
     * O Value Object Telefone é convertido de volta para uma String.
     *
     * @param domain O objeto de domínio Cliente a ser convertido.
     * @return O ClienteDTO, ou null se o objeto de domínio for nulo.
     */
    public static ClienteDTO toDTO(Cliente domain) {
        if (domain == null) return null;
        return new ClienteDTO(
                domain.getId(),
                domain.getNome(),
                domain.getEmail(),
                domain.getTelefone() != null ? domain.getTelefone().getNumero() : null
        );
    }

    /**
     * Converte um objeto Cliente de domínio para um ClienteEntity para persistência na infraestrutura.
     *
     * @param domain O objeto de domínio Cliente a ser convertido.
     * @return A entidade ClienteEntity, ou null se o objeto de domínio for nulo.
     */
    public static ClienteEntity toEntity(Cliente domain) {
        if (domain == null) return null;
        return new ClienteEntity(
                domain.getId(),
                domain.getNome(),
                domain.getEmail(),
                domain.getTelefone() != null ? domain.getTelefone().getNumero() : null
        );
    }

    /**
     * Converte uma lista de ClienteEntity (infraestrutura) para uma lista de Cliente (domínio).
     *
     * @param entities A lista de entidades a ser convertida.
     * @return Uma lista de objetos de domínio Cliente.
     */
    public static List<Cliente> toDomainList(List<ClienteEntity> entities) {
        return entities.stream()
                .map(ClienteMapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Converte uma lista de Cliente (domínio) para uma lista de ClienteDTO (adapter).
     *
     * @param domainList A lista de objetos de domínio a ser convertida.
     * @return Uma lista de ClienteDTOs.
     */
    public static List<ClienteDTO> toDTOList(List<Cliente> domainList) {
        return domainList.stream()
                .map(ClienteMapper::toDTO)
                .collect(Collectors.toList());
    }
}
