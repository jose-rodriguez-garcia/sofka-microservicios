package com.sofka.msclientes;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sofka.msclientes.application.service.ClienteService;
import com.sofka.msclientes.domain.model.Cliente;
import com.sofka.msclientes.infrastructure.controller.ClienteController;
import com.sofka.msclientes.infrastructure.dto.ClienteDtos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@ExtendWith(MockitoExtension.class)
public class ClienteControllerTest {
  private MockMvc mvc;
  @Mock private ClienteService service;

  @InjectMocks
  private ClienteController controller;

  private ObjectMapper om = new ObjectMapper();

  @BeforeEach
  void setup() {
      mvc = MockMvcBuilders.standaloneSetup(controller).build();
  }

  @Test
  void crear_cliente_ok() throws Exception {
    ClienteDtos.CreateOrUpdate req = new ClienteDtos.CreateOrUpdate();
    req.nombre="Jose Lema"; req.identificacion="CC1"; req.clienteId="jose1"; req.contrasena="1234"; req.estado=true;
    Mockito.when(service.create(Mockito.any())).thenReturn(new Cliente(1L, "Jose Lema","M",30,"CC1","dir","098","jose1","1234",true));
    mvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsString(req)))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.id").value(1))
      .andExpect(jsonPath("$.clienteId").value("jose1"));
  }
}
