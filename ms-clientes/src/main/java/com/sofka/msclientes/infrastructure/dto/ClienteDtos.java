package com.sofka.msclientes.infrastructure.dto;

import jakarta.validation.constraints.NotBlank;

public class ClienteDtos {
  public static class CreateOrUpdate {
    @NotBlank public String nombre;
    public String genero;
    public Integer edad;
    @NotBlank public String identificacion;
    public String direccion;
    public String telefono;
    @NotBlank public String clienteId;
    public String contrasena;
    public boolean estado = true;
  }
  public static class Response {
    public Long id; public String nombre; public String genero; public Integer edad; public String identificacion;
    public String direccion; public String telefono; public String clienteId; public boolean estado;
  }
}
