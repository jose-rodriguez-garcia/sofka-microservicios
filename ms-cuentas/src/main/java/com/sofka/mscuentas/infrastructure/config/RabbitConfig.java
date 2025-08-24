package com.sofka.mscuentas.infrastructure.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
  @Bean
  public DirectExchange clientesExchange(){
    return new DirectExchange("clientes.events", true, false);
  }
  @Bean
  public Queue mscuentasQueue(){
    return new Queue("mscuentas.clientes.q", true);
  }
  @Bean
  public Binding binding(){
    return BindingBuilder.bind(mscuentasQueue()).to(clientesExchange()).with("cliente.changed");
  }
}
