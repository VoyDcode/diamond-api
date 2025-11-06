package com.diamond.diamondapi.service;

import com.diamond.diamondapi.domain.Gemstone;
import com.diamond.diamondapi.repository.GemstoneRepository;
import com.diamond.diamondapi.repository.GemstoneSpecifications;
import com.diamond.diamondapi.web.ResourceNotFoundException;
import com.diamond.diamondapi.web.dto.GemstoneDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import static org.springframework.data.jpa.domain.Specification.where;

/**
 * Service layer for {@link Gemstone} operations.
 *
 * <p>
 * Encapsulating business logic in a dedicated service makes unit testing
 * easier and keeps controllers lean. This class exposes methods for
 * retrieving, creating, updating and deleting gemstones as well as
 * performing paginated searches using {@link Specification} objects.
 * </p>
 */
@Service
public class GemstoneService {

    private final GemstoneRepository repository;

    public GemstoneService(GemstoneRepository repository) {
        this.repository = repository;
    }

    /**
     * Returns a page of gemstones matching the provided search criteria.
     *
     * @param q          optional name fragment to search (case insensitive)
     * @param cor        optional color filter
     * @param pureza     optional clarity filter
     * @param corte      optional cut filter
     * @param quilateMin optional minimum carat weight
     * @param quilateMax optional maximum carat weight
     * @param precoMin   optional minimum price
     * @param precoMax   optional maximum price
     * @param disponivel optional availability filter
     * @param pageable   paging and sorting options
     * @return a page of gemstones
     */
    public Page<Gemstone> search(String q,
                                 String cor,
                                 String pureza,
                                 String corte,
                                 BigDecimal quilateMin,
                                 BigDecimal quilateMax,
                                 BigDecimal precoMin,
                                 BigDecimal precoMax,
                                 Boolean disponivel,
                                 Pageable pageable) {
        Specification<Gemstone> spec = where(GemstoneSpecifications.nomeContains(q))
                .and(GemstoneSpecifications.porCor(cor))
                .and(GemstoneSpecifications.porPureza(pureza))
                .and(GemstoneSpecifications.porCorte(corte))
                .and(GemstoneSpecifications.quilateMin(quilateMin))
                .and(GemstoneSpecifications.quilateMax(quilateMax))
                .and(GemstoneSpecifications.precoMin(precoMin))
                .and(GemstoneSpecifications.precoMax(precoMax))
                .and(GemstoneSpecifications.disponivel(disponivel));
        return repository.findAll(spec, pageable);
    }

    /**
     * Retrieves a gemstone by its identifier.
     *
     * @param id the gemstone id
     * @return the gemstone entity
     * @throws ResourceNotFoundException if the gemstone does not exist
     */
    public Gemstone getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gemstone %d não encontrada".formatted(id)));
    }

    /**
     * Creates a new gemstone from the provided DTO.
     *
     * @param dto the data transfer object containing gemstone attributes
     * @return the saved gemstone entity
     */
    public Gemstone create(GemstoneDTO dto) {
        Gemstone entity = new Gemstone();
        copyFields(entity, dto);
        // set default availability if null
        if (dto.disponivel() != null) {
            entity.setDisponivel(dto.disponivel());
        }
        return repository.save(entity);
    }

    /**
     * Updates an existing gemstone with the values from the provided DTO.
     *
     * @param id  the gemstone id to update
     * @param dto the data transfer object containing updated values
     * @return the updated gemstone entity
     * @throws ResourceNotFoundException if the gemstone does not exist
     */
    public Gemstone update(Long id, GemstoneDTO dto) {
        Gemstone existing = getById(id);
        copyFields(existing, dto);
        if (dto.disponivel() != null) {
            existing.setDisponivel(dto.disponivel());
        }
        return repository.save(existing);
    }

    /**
     * Changes the availability flag of a gemstone.
     *
     * @param id        the gemstone id
     * @param disponivel the new availability state
     * @return the updated gemstone entity
     */
    public Gemstone toggleDisponivel(Long id, boolean disponivel) {
        Gemstone entity = getById(id);
        entity.setDisponivel(disponivel);
        return repository.save(entity);
    }

    /**
     * Deletes a gemstone by its identifier.
     *
     * @param id the gemstone id
     * @throws ResourceNotFoundException if the gemstone does not exist
     */
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Gemstone %d não encontrada".formatted(id));
        }
        repository.deleteById(id);
    }

    /**
     * Copies values from a DTO into the entity. Reused by both create and update.
     *
     * @param entity the gemstone entity
     * @param dto    the data transfer object
     */
    private void copyFields(Gemstone entity, GemstoneDTO dto) {
        entity.setNome(dto.nome());
        entity.setCor(dto.cor());
        entity.setPureza(dto.pureza());
        entity.setCorte(dto.corte());
        entity.setQuilate(dto.quilate());
        entity.setPreco(dto.preco());
        entity.setCertificacao(dto.certificacao());
    }
}