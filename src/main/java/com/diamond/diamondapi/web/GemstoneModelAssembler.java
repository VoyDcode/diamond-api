package com.diamond.diamondapi.web;

import com.diamond.diamondapi.domain.Gemstone;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class GemstoneModelAssembler implements RepresentationModelAssembler<Gemstone, EntityModel<Gemstone>> {
    @Override
    public EntityModel<Gemstone> toModel(Gemstone entity) {
        return EntityModel.of(entity,
                linkTo(methodOn(GemstoneController.class).getById(entity.getId())).withSelfRel(),
                linkTo(methodOn(GemstoneController.class).list(null, null, null, null, null, null, null, null, null, null)).withRel("gemstones"));
    }
}
