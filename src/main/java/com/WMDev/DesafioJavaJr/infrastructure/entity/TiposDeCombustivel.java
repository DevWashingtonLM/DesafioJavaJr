package com.WMDev.DesafioJavaJr.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "tipo_combustivel")
@Getter@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class TiposDeCombustivel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "preço_por_litro")
    private BigDecimal precoPorLitro;
}
