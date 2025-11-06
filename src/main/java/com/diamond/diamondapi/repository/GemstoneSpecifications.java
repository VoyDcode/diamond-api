package com.diamond.diamondapi.repository;

import com.diamond.diamondapi.domain.Gemstone;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class GemstoneSpecifications {

    public static Specification<Gemstone> nomeContains(String q) {
        return (root, query, cb) -> q == null || q.isBlank() ? null :
                cb.like(cb.lower(root.get("nome")), "%" + q.toLowerCase() + "%");
    }

    public static Specification<Gemstone> porCor(String cor) {
        return (root, query, cb) -> cor == null || cor.isBlank() ? null :
                cb.equal(cb.lower(root.get("cor")), cor.toLowerCase());
    }

    public static Specification<Gemstone> porPureza(String p) {
        return (root, query, cb) -> p == null || p.isBlank() ? null :
                cb.equal(cb.lower(root.get("pureza")), p.toLowerCase());
    }

    public static Specification<Gemstone> porCorte(String c) {
        return (root, query, cb) -> c == null || c.isBlank() ? null :
                cb.equal(cb.lower(root.get("corte")), c.toLowerCase());
    }

    public static Specification<Gemstone> quilateMin(BigDecimal min) {
        return (root, query, cb) -> min == null ? null :
                cb.greaterThanOrEqualTo(root.get("quilate"), min);
    }

    public static Specification<Gemstone> quilateMax(BigDecimal max) {
        return (root, query, cb) -> max == null ? null :
                cb.lessThanOrEqualTo(root.get("quilate"), max);
    }

    public static Specification<Gemstone> precoMin(BigDecimal min) {
        return (root, query, cb) -> min == null ? null :
                cb.greaterThanOrEqualTo(root.get("preco"), min);
    }

    public static Specification<Gemstone> precoMax(BigDecimal max) {
        return (root, query, cb) -> max == null ? null :
                cb.lessThanOrEqualTo(root.get("preco"), max);
    }

    public static Specification<Gemstone> disponivel(Boolean disp) {
        return (root, query, cb) -> disp == null ? null :
                cb.equal(root.get("disponivel"), disp);
    }
}
