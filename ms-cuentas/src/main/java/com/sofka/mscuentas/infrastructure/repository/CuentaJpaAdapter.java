package com.sofka.mscuentas.infrastructure.repository;

import com.sofka.mscuentas.domain.model.Cuenta;
import com.sofka.mscuentas.domain.port.CuentaRepository;
import com.sofka.mscuentas.infrastructure.entity.CuentaEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CuentaJpaAdapter implements CuentaRepository {
  private final SpringDataCuentaRepository jpa;
  public CuentaJpaAdapter(SpringDataCuentaRepository jpa){ this.jpa=jpa; }

  private Cuenta toDomain(CuentaEntity e){
    return new Cuenta(e.getId(), e.getNumero(), e.getTipo(), e.getSaldoInicial(), e.isEstado(), e.getClienteId());
  }
  private CuentaEntity toEntity(Cuenta d){
    CuentaEntity e = new CuentaEntity();
    e.setId(d.getId()); e.setNumero(d.getNumero()); e.setTipo(d.getTipo());
    e.setSaldoInicial(d.getSaldoInicial()); e.setEstado(d.isEstado()); e.setClienteId(d.getClienteId());
    return e;
  }

  @Override public Cuenta save(Cuenta c){ return toDomain(jpa.save(toEntity(c))); }
  @Override public Optional<Cuenta> findById(Long id){ return jpa.findById(id).map(this::toDomain); }
  @Override public Optional<Cuenta> findByNumero(String numero){ return jpa.findByNumero(numero).map(this::toDomain); }
  @Override public List<Cuenta> findAll(){ return jpa.findAll().stream().map(this::toDomain).collect(Collectors.toList()); }
  @Override public void deleteById(Long id){ jpa.deleteById(id); }
}
