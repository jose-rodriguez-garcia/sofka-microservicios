package com.sofka.msclientes.domain.model;

public class Persona {
  private Long id;
  private String nombre;
  private String genero;
  private Integer edad;
  private String identificacion;
  private String direccion;
  private String telefono;

  public Persona(Long id, String nombre, String genero, Integer edad, String identificacion, String direccion, String telefono) {
    if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("nombre requerido");
    if (identificacion == null || identificacion.isBlank()) throw new IllegalArgumentException("identificación requerida");
    this.id = id; this.nombre = nombre; this.genero = genero; this.edad = edad;
    this.identificacion = identificacion; this.direccion = direccion; this.telefono = telefono;
  }
  public Long getId(){return id;} public String getNombre(){return nombre;} public String getGenero(){return genero;}
  public Integer getEdad(){return edad;} public String getIdentificacion(){return identificacion;}
  public String getDireccion(){return direccion;} public String getTelefono(){return telefono;}
  public void setId(Long id){this.id=id;} public void setNombre(String n){this.nombre=n;}
  public void setGenero(String g){this.genero=g;} public void setEdad(Integer e){this.edad=e;}
  public void setIdentificacion(String i){this.identificacion=i;} public void setDireccion(String d){this.direccion=d;}
  public void setTelefono(String t){this.telefono=t;}
}
