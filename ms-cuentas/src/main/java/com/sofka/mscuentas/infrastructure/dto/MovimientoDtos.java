package com.sofka.mscuentas.infrastructure.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

public class MovimientoDtos {
  public static class Create {
    @NotNull public Long cuentaId;
    @NotNull public BigDecimal valor; // positivo=depósito; negativo=retiro
    public String tipo;
  }
  public static class Response {
    public Long id; public OffsetDateTime fecha; public String tipo; public BigDecimal valor; public BigDecimal saldo; public Long cuentaId;
  }
  public static class ReportItem {
    public String fecha;
    public String cliente;
    public String numeroCuenta;
    public String tipo;
    public BigDecimal saldoInicial;
    public boolean estado;
    public BigDecimal movimiento;
    public BigDecimal saldoDisponible;
  }
  public static class ReportResponse {
    public List<ReportItem> items;
  }
}
