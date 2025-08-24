package com.sofka.mscuentas.domain.model;

import java.math.BigDecimal;

public class Cuenta {
  private Long id;
  private String numero;
  private String tipo;
  private BigDecimal saldoInicial;
  private boolean estado;
  private String clienteId; // referencia al ms-clientes

  public Cuenta(Long id, String numero, String tipo, BigDecimal saldoInicial, boolean estado, String clienteId) {
    if (numero==null || numero.isBlank()) throw new IllegalArgumentException("numero requerido");
    if (saldoInicial==null) saldoInicial = BigDecimal.ZERO;
    this.id=id; this.numero=numero; this.tipo=tipo; this.saldoInicial=saldoInicial; this.estado=estado; this.clienteId=clienteId;
  }
  public Long getId(){return id;} public String getNumero(){return numero;} public String getTipo(){return tipo;}
  public BigDecimal getSaldoInicial(){return saldoInicial;} public boolean isEstado(){return estado;} public String getClienteId(){return clienteId;}
  public void setId(Long id){this.id=id;} public void setNumero(String n){this.numero=n;} public void setTipo(String t){this.tipo=t;}
  public void setSaldoInicial(BigDecimal s){this.saldoInicial=s;} public void setEstado(boolean e){this.estado=e;}
  public void setClienteId(String c){this.clienteId=c;}
}
