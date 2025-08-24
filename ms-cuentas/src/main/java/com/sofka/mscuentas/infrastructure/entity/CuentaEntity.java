package com.sofka.mscuentas.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;

import java.math.BigDecimal;

@Entity @Table(name="cuentas")
@Getter @Setter
public class CuentaEntity {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable=false, unique=true) private String numero;
  private String tipo;
  @Column(precision = 14, scale = 2) private BigDecimal saldoInicial;
  @Column(nullable=false) private boolean estado = true;
  @Column(nullable=false) private String clienteId;
}
