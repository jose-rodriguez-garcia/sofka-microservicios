package com.sofka.mscuentas.infrastructure.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class CuentaDtos {
  public static class Create {
    @NotBlank public String numero;
    public String tipo;
    @NotNull public BigDecimal saldoInicial;
    public boolean estado = true;
    @NotBlank public String clienteId;
  }
  public static class Update {
    public String tipo; public Boolean estado;
  }
  public static class Response {
    public Long id; public String numero; public String tipo; public BigDecimal saldoInicial; public boolean estado; public String clienteId;
  }
}
