package com.sofka.msclientes.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;

@Entity @Table(name="clientes")
@Getter @Setter
public class ClienteEntity {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable=false) private String nombre;
  private String genero;
  private Integer edad;
  @Column(nullable=false, unique=true) private String identificacion;
  private String direccion;
  private String telefono;
  @Column(nullable=false, unique=true) private String clienteId;
  private String contrasena;
  @Column(nullable=false) private boolean estado=true;
}
