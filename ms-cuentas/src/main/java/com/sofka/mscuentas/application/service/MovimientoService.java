package com.sofka.mscuentas.application.service;

import com.sofka.mscuentas.domain.model.Cuenta;
import com.sofka.mscuentas.domain.model.Movimiento;
import com.sofka.mscuentas.domain.port.CuentaRepository;
import com.sofka.mscuentas.domain.port.MovimientoRepository;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

public class MovimientoService {
  private final MovimientoRepository movRepo;
  private final CuentaRepository cuentaRepo;

  public MovimientoService(MovimientoRepository movRepo, CuentaRepository cuentaRepo) {
    this.movRepo = movRepo; this.cuentaRepo = cuentaRepo;
  }

  public Movimiento registrar(Long cuentaId, String tipo, BigDecimal valor) {
    Cuenta c = cuentaRepo.findById(cuentaId).orElseThrow(() -> new NoSuchElementException("Cuenta no encontrada"));
    // saldo disponible = último saldo si hay movimientos, sino saldoInicial
    List<Movimiento> historial = movRepo.findByCuentaIdOrderByFechaAsc(cuentaId);
    BigDecimal saldoActual = historial.isEmpty() ? c.getSaldoInicial() : historial.get(historial.size()-1).getSaldo();
    BigDecimal nuevoSaldo = saldoActual.add(valor); // valor puede ser negativo o positivo (F2)
    if (nuevoSaldo.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Saldo no disponible");
    }
    Movimiento m = new Movimiento(null, OffsetDateTime.now(), tipo, valor, nuevoSaldo, cuentaId);
    return movRepo.save(m);
  }

  public List<Movimiento> movimientosPorClienteYFechas(String clienteId, OffsetDateTime desde, OffsetDateTime hasta){
    return movRepo.findByClienteAndFechaBetween(clienteId, desde, hasta);
  }
}
