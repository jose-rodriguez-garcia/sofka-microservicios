package com.sofka.mscuentas.domain.port;

import com.sofka.mscuentas.domain.model.Cuenta;
import java.util.List;
import java.util.Optional;

public interface CuentaRepository {
  Cuenta save(Cuenta c);
  Optional<Cuenta> findById(Long id);
  Optional<Cuenta> findByNumero(String numero);
  List<Cuenta> findAll();
  void deleteById(Long id);
}
