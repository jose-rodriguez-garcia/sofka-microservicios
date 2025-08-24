package com.sofka.mscuentas.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity @Table(name="movimientos")
@Getter @Setter
public class MovimientoEntity {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private OffsetDateTime fecha;
  private String tipo;
  @Column(precision=14, scale=2) private BigDecimal valor;
  @Column(precision=14, scale=2) private BigDecimal saldo;
  @Column(name = "cuenta_id") private Long cuentaId;
}
