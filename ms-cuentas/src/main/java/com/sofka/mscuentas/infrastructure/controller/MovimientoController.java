package com.sofka.mscuentas.infrastructure.controller;

import com.sofka.mscuentas.application.service.MovimientoService;
import com.sofka.mscuentas.domain.model.Movimiento;
import com.sofka.mscuentas.infrastructure.dto.MovimientoDtos;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movimientos")
public class MovimientoController {
  private final MovimientoService service;
  public MovimientoController(MovimientoService service){this.service=service;}

  @PostMapping
  public MovimientoDtos.Response create(@Valid @RequestBody MovimientoDtos.Create req){
    Movimiento m = service.registrar(req.cuentaId, req.tipo, req.valor);
    MovimientoDtos.Response r = new MovimientoDtos.Response();
    r.id=m.getId(); r.fecha=m.getFecha(); r.tipo=m.getTipo(); r.valor=m.getValor(); r.saldo=m.getSaldo(); r.cuentaId=m.getCuentaId();
    return r;
  }
}
