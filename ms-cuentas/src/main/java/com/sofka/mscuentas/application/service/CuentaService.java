package com.sofka.mscuentas.application.service;

import com.sofka.mscuentas.domain.model.Cuenta;
import com.sofka.mscuentas.domain.port.CuentaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

public class CuentaService {
  private final CuentaRepository repo;

  public CuentaService(CuentaRepository repo) { this.repo = repo; }

  public Cuenta create(String numero, String tipo, BigDecimal saldoInicial, boolean estado, String clienteId) {
    return repo.save(new Cuenta(null, numero, tipo, saldoInicial, estado, clienteId));
  }

  public Cuenta update(Long id, String tipo, Boolean estado) {
    Cuenta c = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Cuenta no encontrada"));
    if (tipo!=null) c.setTipo(tipo);
    if (estado!=null) c.setEstado(estado);
    return repo.save(c);
  }

  public Cuenta get(Long id){ return repo.findById(id).orElseThrow(() -> new NoSuchElementException("Cuenta no encontrada")); }
  public List<Cuenta> list(){ return repo.findAll(); }
  public void delete(Long id){ repo.deleteById(id); }
}
