package com.sofka.msclientes.domain.model;

public class Cliente extends Persona {
  private String clienteId;
  private String contrasena;
  private boolean estado;

  public Cliente(Long id, String nombre, String genero, Integer edad, String identificacion, String direccion, String telefono,
                 String clienteId, String contrasena, boolean estado) {
    super(id, nombre, genero, edad, identificacion, direccion, telefono);
    if (clienteId == null || clienteId.isBlank()) throw new IllegalArgumentException("clienteId requerido");
    this.clienteId = clienteId; this.contrasena = contrasena; this.estado = estado;
  }
  public String getClienteId(){return clienteId;}
  public String getContrasena(){return contrasena;}
  public boolean isEstado(){return estado;}
  public void setClienteId(String c){this.clienteId=c;}
  public void setContrasena(String c){this.contrasena=c;}
  public void setEstado(boolean e){this.estado=e;}
}
