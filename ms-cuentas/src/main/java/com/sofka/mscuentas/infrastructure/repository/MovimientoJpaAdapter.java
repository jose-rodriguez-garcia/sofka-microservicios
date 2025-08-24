package com.sofka.mscuentas.infrastructure.repository;

import com.sofka.mscuentas.domain.model.Movimiento;
import com.sofka.mscuentas.domain.port.MovimientoRepository;
import com.sofka.mscuentas.infrastructure.entity.MovimientoEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class MovimientoJpaAdapter implements MovimientoRepository {
  private final SpringDataMovimientoRepository jpa;
  public MovimientoJpaAdapter(SpringDataMovimientoRepository jpa){ this.jpa=jpa; }

  private Movimiento toDomain(MovimientoEntity e){
    return new Movimiento(e.getId(), e.getFecha(), e.getTipo(), e.getValor(), e.getSaldo(), e.getCuentaId());
  }
  private MovimientoEntity toEntity(Movimiento d){
    MovimientoEntity e = new MovimientoEntity();
    e.setId(d.getId()); e.setFecha(d.getFecha()); e.setTipo(d.getTipo());
    e.setValor(d.getValor()); e.setSaldo(d.getSaldo()); e.setCuentaId(d.getCuentaId());
    return e;
  }

  @Override public Movimiento save(Movimiento m){ return toDomain(jpa.save(toEntity(m))); }
  @Override public List<Movimiento> findByCuentaIdOrderByFechaAsc(Long cuentaId){
    return jpa.findByCuentaIdOrderByFechaAsc(cuentaId).stream().map(this::toDomain).collect(Collectors.toList());
  }
  @Override public List<Movimiento> findByClienteAndFechaBetween(String clienteId, java.time.OffsetDateTime desde, java.time.OffsetDateTime hasta){
    return jpa.findByClienteAndFechaBetween(clienteId, desde, hasta).stream().map(this::toDomain).collect(Collectors.toList());
  }
}
