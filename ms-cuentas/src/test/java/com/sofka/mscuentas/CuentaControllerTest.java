package com.sofka.mscuentas;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sofka.mscuentas.application.service.CuentaService;
import com.sofka.mscuentas.domain.model.Cuenta;
import com.sofka.mscuentas.infrastructure.controller.CuentaController;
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

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class CuentaControllerTest {
    private MockMvc mockMvc;

    @Mock
    private CuentaService cuentaService;

    @InjectMocks
    private CuentaController controller;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        objectMapper = new ObjectMapper();
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void crearCuenta_DeberiaRetornarCuentaCreada() throws Exception {
        // Arrange
        Cuenta cuentaMock = new Cuenta(1L, "123456", "Ahorros", new BigDecimal(1000), true, "1");

        Mockito.when(cuentaService.create(cuentaMock.getNumero(),cuentaMock.getTipo(),cuentaMock.getSaldoInicial(),cuentaMock.isEstado(),cuentaMock.getClienteId())).thenReturn(cuentaMock);

        // Act & Assert
        mockMvc.perform(post("/cuentas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cuentaMock)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numero").value("123456"))
                .andExpect(jsonPath("$.tipo").value("Ahorros"))
                .andExpect(jsonPath("$.saldoInicial").value(1000))
                .andExpect(jsonPath("$.estado").value(true))
                .andExpect(jsonPath("$.clienteId").value("1"));
    }
}
