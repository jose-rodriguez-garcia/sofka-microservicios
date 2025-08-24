package com.sofka.mscuentas.infrastructure.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Mantiene un cache de clientes (id->estado/nombre) para validaciones locales */
@Component
public class ClienteChangedListener {
  private final Map<String, Boolean> clientesActivos = new ConcurrentHashMap<>();
  private final Map<String, String> nombres = new ConcurrentHashMap<>();

  @RabbitListener(queues = "mscuentas.clientes.q")
  public void onClienteChanged(Map<String,Object> payload){
    String clienteId = (String) payload.get("clienteId");
    Boolean estado = (Boolean) payload.get("estado");
    String nombre = (String) payload.get("nombre");
    if (clienteId != null && estado != null) {
      clientesActivos.put(clienteId, estado);
      if (nombre != null) nombres.put(clienteId, nombre);
    }
  }

  public boolean isActivo(String clienteId){ return clientesActivos.getOrDefault(clienteId, true); }
  public String nombre(String clienteId){ return nombres.getOrDefault(clienteId, clienteId); }
}
