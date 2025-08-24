package com.sofka.msclientes.application.service;

import com.sofka.msclientes.domain.model.Cliente;
import com.sofka.msclientes.domain.port.ClienteRepository;

import java.util.List;
import java.util.NoSuchElementException;

public class ClienteService {
  private final ClienteRepository repo;
  private final EventPublisher publisher;

  public ClienteService(ClienteRepository repo, EventPublisher publisher) {
    this.repo = repo;
    this.publisher = publisher;
  }

  public Cliente create(Cliente c) {
    Cliente saved = repo.save(c);
    publisher.publishClienteChanged(saved, "CREATED");
    return saved;
  }

  public Cliente update(Long id, Cliente c) {
    Cliente current = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Cliente no encontrado"));
    current.setNombre(c.getNombre());
    current.setGenero(c.getGenero());
    current.setEdad(c.getEdad());
    current.setIdentificacion(c.getIdentificacion());
    current.setDireccion(c.getDireccion());
    current.setTelefono(c.getTelefono());
    current.setClienteId(c.getClienteId());
    current.setContrasena(c.getContrasena());
    current.setEstado(c.isEstado());
    Cliente saved = repo.save(current);
    publisher.publishClienteChanged(saved, "UPDATED");
    return saved;
  }

  public Cliente get(Long id){ return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Cliente no encontrado")); }
  public List<Cliente> list(){ return repo.findAll(); }
  public void delete(Long id){ repo.deleteById(id); }
  public interface EventPublisher {
    void publishClienteChanged(Cliente c, String eventType);
  }
}
