package com.WMDev.DesafioJavaJr.infrastructure.repository;

import com.WMDev.DesafioJavaJr.infrastructure.entity.Abastecimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AbastecimentoRepository extends JpaRepository<Abastecimento, Integer> {
}
