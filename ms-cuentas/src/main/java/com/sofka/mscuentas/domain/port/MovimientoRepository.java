package com.sofka.mscuentas.domain.port;

import com.sofka.mscuentas.domain.model.Movimiento;
import java.time.OffsetDateTime;
import java.util.List;

public interface MovimientoRepository {
  Movimiento save(Movimiento m);
  List<Movimiento> findByCuentaIdOrderByFechaAsc(Long cuentaId);
  List<Movimiento> findByClienteAndFechaBetween(String clienteId, OffsetDateTime desde, OffsetDateTime hasta);
}
