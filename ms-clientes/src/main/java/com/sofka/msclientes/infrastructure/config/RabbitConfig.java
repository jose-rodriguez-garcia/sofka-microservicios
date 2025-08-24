package com.sofka.msclientes.infrastructure.config;

import org.springframework.amqp.core.DirectExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
  @Bean
  public DirectExchange clientesExchange(){
    return new DirectExchange("clientes.events", true, false);
  }
}
