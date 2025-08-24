package com.sofka.mscuentas;

import com.sofka.mscuentas.application.service.MovimientoService;
import com.sofka.mscuentas.domain.model.Cuenta;
import com.sofka.mscuentas.domain.model.Movimiento;
import com.sofka.mscuentas.domain.port.CuentaRepository;
import com.sofka.mscuentas.domain.port.MovimientoRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;

public class MovimientoServiceTest {

  @Test
  void saldo_no_disponible_lanza_error(){
    MovimientoRepository mrepo = Mockito.mock(MovimientoRepository.class);
    CuentaRepository crepo = Mockito.mock(CuentaRepository.class);
    MovimientoService service = new MovimientoService(mrepo, crepo);

    Mockito.when(crepo.findById(1L)).thenReturn(Optional.of(new Cuenta(1L, "478758", "Ahorro", new BigDecimal("2000"), true, "jose")));
    Mockito.when(mrepo.findByCuentaIdOrderByFechaAsc(1L)).thenReturn(new ArrayList<>());

    IllegalArgumentException ex = Assertions.assertThrows(IllegalArgumentException.class, () -> {
      service.registrar(1L, "Retiro", new BigDecimal("-2500"));
    });
    Assertions.assertEquals("Saldo no disponible", ex.getMessage());
  }

  @Test
  void deposito_actualiza_saldo(){
    MovimientoRepository mrepo = Mockito.mock(MovimientoRepository.class);
    CuentaRepository crepo = Mockito.mock(CuentaRepository.class);
    MovimientoService service = new MovimientoService(mrepo, crepo);

    Mockito.when(crepo.findById(1L)).thenReturn(Optional.of(new Cuenta(1L, "225487", "Corriente", new BigDecimal("100"), true, "marianela")));
    Mockito.when(mrepo.findByCuentaIdOrderByFechaAsc(1L)).thenReturn(new ArrayList<>());

    Mockito.when(mrepo.save(Mockito.any())).thenAnswer(inv -> inv.getArgument(0));

    Movimiento m = service.registrar(1L, "Deposito", new BigDecimal("600"));
    Assertions.assertEquals(new BigDecimal("700"), m.getSaldo());
  }
}
