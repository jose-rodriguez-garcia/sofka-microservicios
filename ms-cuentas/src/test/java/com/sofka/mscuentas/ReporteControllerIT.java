package com.sofka.mscuentas;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sofka.mscuentas.domain.model.Cuenta;
import com.sofka.mscuentas.domain.model.Movimiento;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class ReporteControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private Long cuentaId;

    @BeforeEach
    void setUp() throws Exception {
        // 1. Crear cuenta de prueba mediante el endpoint real
        // Creamos una cuenta de prueba
        Cuenta cuenta = new Cuenta(1L, "99999", "Ahorros", new BigDecimal(5000), true, "1");

        String cuentaJson = mockMvc.perform(post("/cuentas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cuenta)))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Cuenta savedCuenta = objectMapper.readValue(cuentaJson, Cuenta.class);
        this.cuentaId = savedCuenta.getId();

        // 2. Crear movimientos asociados a la cuenta
        Movimiento m1 = new Movimiento(null, OffsetDateTime.now(), "Deposito",
        BigDecimal.valueOf(1000), BigDecimal.valueOf(6000), this.cuentaId);

        Movimiento m2 = new Movimiento(null, OffsetDateTime.now(), "Retiro",
        BigDecimal.valueOf(-500), BigDecimal.valueOf(5500), this.cuentaId);

        mockMvc.perform(post("/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(m1)))
                .andExpect(status().isOk());

        mockMvc.perform(post("/movimientos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(m2)))
                .andExpect(status().isOk());
    }

    @Test
    void generarReporte_DeberiaRetornarMovimientos() throws Exception {
        mockMvc.perform(get("/reportes")
                        .param("fechaInicio", OffsetDateTime.now().minusDays(1).toString())
                        .param("fechaFin", OffsetDateTime.now().plusDays(1).toString())
                        .param("clienteId", "1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].tipoMovimiento").value("Deposito"))
                .andExpect(jsonPath("$[1].tipoMovimiento").value("Retiro"));
    }
}