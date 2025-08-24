package com.sofka.msclientes.infrastructure.messaging;

import com.sofka.msclientes.application.service.ClienteService;
import com.sofka.msclientes.domain.model.Cliente;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ClienteEventPublisher implements ClienteService.EventPublisher {
  private final RabbitTemplate rabbit;
  public static final String EXCHANGE = "clientes.events";
  public ClienteEventPublisher(RabbitTemplate rabbit){ this.rabbit = rabbit; }

  @Override
  public void publishClienteChanged(Cliente c, String eventType) {
    Map<String,Object> payload = Map.of(
      "eventType", eventType,
      "clienteId", c.getClienteId(),
      "estado", c.isEstado(),
      "nombre", c.getNombre()
    );
    rabbit.convertAndSend(EXCHANGE, "cliente.changed", payload);
  }
}
