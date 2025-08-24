package com.sofka.mscuentas.infrastructure.repository;

import com.sofka.mscuentas.infrastructure.entity.CuentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataCuentaRepository extends JpaRepository<CuentaEntity, Long> {
  Optional<CuentaEntity> findByNumero(String numero);
}
