package com.sofka.msclientes.infrastructure.repository;

import com.sofka.msclientes.domain.model.Cliente;
import com.sofka.msclientes.domain.port.ClienteRepository;
import com.sofka.msclientes.infrastructure.entity.ClienteEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ClienteJpaAdapter implements ClienteRepository {
  private final SpringDataClienteRepository jpa;
  public ClienteJpaAdapter(SpringDataClienteRepository jpa){ this.jpa = jpa; }

  private Cliente toDomain(ClienteEntity e){
    return new Cliente(e.getId(), e.getNombre(), e.getGenero(), e.getEdad(), e.getIdentificacion(), e.getDireccion(), e.getTelefono(), e.getClienteId(), e.getContrasena(), e.isEstado());
  }
  private ClienteEntity toEntity(Cliente d){
    ClienteEntity e = new ClienteEntity();
    e.setId(d.getId()); e.setNombre(d.getNombre()); e.setGenero(d.getGenero()); e.setEdad(d.getEdad());
    e.setIdentificacion(d.getIdentificacion()); e.setDireccion(d.getDireccion()); e.setTelefono(d.getTelefono());
    e.setClienteId(d.getClienteId()); e.setContrasena(d.getContrasena()); e.setEstado(d.isEstado());
    return e;
  }

  @Override public Cliente save(Cliente c){ return toDomain(jpa.save(toEntity(c))); }
  @Override public Optional<Cliente> findById(Long id){ return jpa.findById(id).map(this::toDomain); }
  @Override public Optional<Cliente> findByClienteId(String cid){ return jpa.findByClienteId(cid).map(this::toDomain); }
  @Override public List<Cliente> findAll(){ return jpa.findAll().stream().map(this::toDomain).collect(Collectors.toList()); }
  @Override public void deleteById(Long id){ jpa.deleteById(id); }
}
