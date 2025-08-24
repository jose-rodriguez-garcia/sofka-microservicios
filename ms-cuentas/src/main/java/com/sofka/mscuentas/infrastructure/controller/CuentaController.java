package com.sofka.mscuentas.infrastructure.controller;

import com.sofka.mscuentas.application.service.CuentaService;
import com.sofka.mscuentas.domain.model.Cuenta;
import com.sofka.mscuentas.infrastructure.dto.CuentaDtos;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
public class CuentaController {
  private final CuentaService service;
  public CuentaController(CuentaService service){this.service=service;}

  @PostMapping
  public CuentaDtos.Response create(@Valid @RequestBody CuentaDtos.Create req){
    Cuenta c = service.create(req.numero, req.tipo, req.saldoInicial, req.estado, req.clienteId);
    return toRes(c);
  }
  @PutMapping("/{id}")
  public CuentaDtos.Response update(@PathVariable Long id, @RequestBody CuentaDtos.Update req){
    Cuenta c = service.update(id, req.tipo, req.estado);
    return toRes(c);
  }
  @GetMapping("/{id}")
  public CuentaDtos.Response get(@PathVariable Long id){ return toRes(service.get(id)); }
  @GetMapping
  public List<CuentaDtos.Response> list(){ return service.list().stream().map(this::toRes).toList(); }
  @DeleteMapping("/{id}")
  public void delete(@PathVariable Long id){ service.delete(id); }

  private CuentaDtos.Response toRes(Cuenta c){
    CuentaDtos.Response r = new CuentaDtos.Response();
    r.id=c.getId(); r.numero=c.getNumero(); r.tipo=c.getTipo(); r.saldoInicial=c.getSaldoInicial(); r.estado=c.isEstado(); r.clienteId=c.getClienteId();
    return r;
  }
}
