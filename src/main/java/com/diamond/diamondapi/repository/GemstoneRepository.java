package com.diamond.diamondapi.repository;

import com.diamond.diamondapi.domain.Gemstone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GemstoneRepository extends JpaRepository<Gemstone, Long>, JpaSpecificationExecutor<Gemstone> { }
