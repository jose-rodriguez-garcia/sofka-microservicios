package com.sofka.mscuentas.infrastructure.config;

import com.sofka.mscuentas.application.service.CuentaService;
import com.sofka.mscuentas.application.service.MovimientoService;
import com.sofka.mscuentas.domain.port.CuentaRepository;
import com.sofka.mscuentas.domain.port.MovimientoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
  @Bean public CuentaService cuentaService(CuentaRepository repo){ return new CuentaService(repo); }
  @Bean public MovimientoService movimientoService(MovimientoRepository mrepo, CuentaRepository crepo){
    return new MovimientoService(mrepo, crepo);
  }
}
