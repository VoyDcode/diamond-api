package com.diamond.diamondapi.web;

import java.math.BigDecimal;
import java.net.URI;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.diamond.diamondapi.domain.Gemstone;
import com.diamond.diamondapi.service.GemstoneService;
import com.diamond.diamondapi.web.dto.GemstoneDTO;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/gemstones")
public class GemstoneController {

    private final GemstoneService service;
    private final GemstoneModelAssembler assembler;

    public GemstoneController(GemstoneService service, GemstoneModelAssembler assembler) {
        this.service = service;
        this.assembler = assembler;
    }

    @GetMapping
    public PagedModel<EntityModel<Gemstone>> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String cor,
            @RequestParam(required = false) String pureza,
            @RequestParam(required = false) String corte,
            @RequestParam(required = false) BigDecimal quilateMin,
            @RequestParam(required = false) BigDecimal quilateMax,
            @RequestParam(required = false) BigDecimal precoMin,
            @RequestParam(required = false) BigDecimal precoMax,
            @RequestParam(required = false) Boolean disponivel,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        Page<Gemstone> page = service.search(q, cor, pureza, corte, quilateMin, quilateMax, precoMin, precoMax, disponivel, pageable);
        
        PagedModel.PageMetadata metadata = new PagedModel.PageMetadata(
                page.getSize(),
                page.getNumber(),
                page.getTotalElements(),
                page.getTotalPages()
        );
        
        PagedModel<EntityModel<Gemstone>> pagedModel = PagedModel.of(
                page.getContent().stream().map(assembler::toModel).toList(),
                metadata
        );
        
        pagedModel.add(linkTo(methodOn(GemstoneController.class).list(q, cor, pureza, corte, quilateMin, quilateMax, precoMin, precoMax, disponivel, pageable)).withSelfRel());
        
        if (page.hasPrevious()) {
            pagedModel.add(linkTo(methodOn(GemstoneController.class).list(q, cor, pureza, corte, quilateMin, quilateMax, precoMin, precoMax, disponivel, page.previousOrFirstPageable())).withRel("prev"));
        }
        
        if (page.hasNext()) {
            pagedModel.add(linkTo(methodOn(GemstoneController.class).list(q, cor, pureza, corte, quilateMin, quilateMax, precoMin, precoMax, disponivel, page.nextPageable())).withRel("next"));
        }
        
        return pagedModel;
    }

    @GetMapping("/{id}")
    public EntityModel<Gemstone> getById(@PathVariable Long id) {
        Gemstone g = service.getById(id);
        return assembler.toModel(g);
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody GemstoneDTO body) {
        Gemstone saved = service.create(body);
        EntityModel<Gemstone> model = assembler.toModel(saved);
        return ResponseEntity.created(URI.create(model.getRequiredLink("self").getHref())).body(model);
    }

    @PutMapping("/{id}")
    public EntityModel<Gemstone> update(@PathVariable Long id, @Valid @RequestBody GemstoneDTO body) {
        Gemstone updated = service.update(id, body);
        return assembler.toModel(updated);
    }

    @PatchMapping("/{id}/status")
    public EntityModel<Gemstone> toggleDisponivel(@PathVariable Long id, @RequestParam boolean disponivel) {
        Gemstone updated = service.toggleDisponivel(id, disponivel);
        return assembler.toModel(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
