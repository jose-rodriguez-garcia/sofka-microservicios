package com.sofka.mscuentas.domain.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class Movimiento {
  private Long id;
  private OffsetDateTime fecha;
  private String tipo;
  private BigDecimal valor;
  private BigDecimal saldo;
  private Long cuentaId;

  public Movimiento(Long id, OffsetDateTime fecha, String tipo, BigDecimal valor, BigDecimal saldo, Long cuentaId) {
    this.id=id; this.fecha=fecha; this.tipo=tipo; this.valor=valor; this.saldo=saldo; this.cuentaId=cuentaId;
  }
  public Long getId(){return id;} public OffsetDateTime getFecha(){return fecha;}
  public String getTipo(){return tipo;} public BigDecimal getValor(){return valor;}
  public BigDecimal getSaldo(){return saldo;} public Long getCuentaId(){return cuentaId;}
}
