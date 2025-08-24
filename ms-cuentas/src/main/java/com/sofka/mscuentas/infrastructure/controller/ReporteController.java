package com.sofka.mscuentas.infrastructure.controller;

import com.sofka.mscuentas.application.service.MovimientoService;
import com.sofka.mscuentas.domain.model.Movimiento;
import com.sofka.mscuentas.infrastructure.dto.MovimientoDtos;
import com.sofka.mscuentas.infrastructure.messaging.ClienteChangedListener;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/reportes")
public class ReporteController {
  private final MovimientoService movService;
  private final ClienteChangedListener cache;

  public ReporteController(MovimientoService movService, ClienteChangedListener cache) {
    this.movService = movService; this.cache = cache;
  }

  // /reportes?clienteId=marianela&desde=2022-02-01&hasta=2022-02-28
  @GetMapping
  public MovimientoDtos.ReportResponse reporte(@RequestParam String clienteId,
     @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime desde,
     @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime hasta) {

    List<Movimiento> movs = movService.movimientosPorClienteYFechas(clienteId, desde, hasta);
    var items = new java.util.ArrayList<MovimientoDtos.ReportItem>();
    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/M/uuuu");

    java.util.Map<Long, java.math.BigDecimal> firstSaldoByCuenta = new java.util.HashMap<>();

    for (Movimiento m : movs){
      if (!firstSaldoByCuenta.containsKey(m.getCuentaId())) {
        // first movimiento we see for this cuenta within range - infer initial by saldo - valor
        firstSaldoByCuenta.put(m.getCuentaId(), m.getSaldo().subtract(m.getValor()));
      }
      MovimientoDtos.ReportItem ri = new MovimientoDtos.ReportItem();
      ri.fecha = m.getFecha().format(fmt);
      ri.cliente = cache.nombre(clienteId);
      ri.numeroCuenta = String.valueOf(m.getCuentaId());
      ri.tipo = "Movimiento";
      ri.saldoInicial = firstSaldoByCuenta.get(m.getCuentaId());
      ri.estado = true;
      ri.movimiento = m.getValor();
      ri.saldoDisponible = m.getSaldo();
      items.add(ri);
    }
    MovimientoDtos.ReportResponse resp = new MovimientoDtos.ReportResponse();
    resp.items = items;
    return resp;
  }
}
