package com.sofka.msclientes.domain.port;

import com.sofka.msclientes.domain.model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteRepository {
  Cliente save(Cliente c);
  Optional<Cliente> findById(Long id);
  Optional<Cliente> findByClienteId(String clienteId);
  List<Cliente> findAll();
  void deleteById(Long id);
}
