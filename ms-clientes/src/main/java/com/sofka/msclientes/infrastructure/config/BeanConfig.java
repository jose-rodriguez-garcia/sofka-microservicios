package com.sofka.msclientes.infrastructure.config;

import com.sofka.msclientes.application.service.ClienteService;
import com.sofka.msclientes.domain.port.ClienteRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
  @Bean
  public ClienteService clienteService(ClienteRepository repo, ClienteService.EventPublisher publisher){
    return new ClienteService(repo, publisher);
  }
}
