package com.sofka.msclientes.infrastructure.repository;

import com.sofka.msclientes.infrastructure.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataClienteRepository extends JpaRepository<ClienteEntity, Long> {
  Optional<ClienteEntity> findByClienteId(String clienteId);
}
