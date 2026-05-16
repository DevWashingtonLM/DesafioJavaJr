package com.WMDev.DesafioJavaJr.infrastructure.repository;

import com.WMDev.DesafioJavaJr.infrastructure.entity.TiposDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoDeCombustivelRepository extends JpaRepository<TiposDeCombustivel, Integer> {

}
