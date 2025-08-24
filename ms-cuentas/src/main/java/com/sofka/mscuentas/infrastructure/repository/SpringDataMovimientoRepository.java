package com.sofka.mscuentas.infrastructure.repository;

import com.sofka.mscuentas.infrastructure.entity.MovimientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;

public interface SpringDataMovimientoRepository extends JpaRepository<MovimientoEntity, Long> {
  List<MovimientoEntity> findByCuentaIdOrderByFechaAsc(Long cuentaId);

  @Query("select m from MovimientoEntity m join CuentaEntity c on m.cuentaId = c.id " +
         "where c.clienteId = :clienteId and m.fecha between :desde and :hasta order by m.fecha asc")
  List<MovimientoEntity> findByClienteAndFechaBetween(@Param("clienteId") String clienteId,
                                                      @Param("desde") OffsetDateTime desde,
                                                      @Param("hasta") OffsetDateTime hasta);
}
