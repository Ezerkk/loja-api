package com.uninter.loja;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class LojaApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void fluxoCompletoCrud() throws Exception {
        mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Ezequiel5202485\",\"clienteDesde\":\"2026-11-27\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Ezequiel5202485"));

        mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Teclado Mecânico Compacto 65%\",\"preco\":249.90,\"estoque\":true}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Teclado Mecânico Compacto 65%"));

        mockMvc.perform(post("/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":1,\"produtoId\":1,\"quantidade\":3}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.quantidade").value(3));

        mockMvc.perform(get("/clientes")).andExpect(status().isOk()).andExpect(jsonPath("$[0].nome").value("Ezequiel5202485"));
        mockMvc.perform(get("/produtos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].preco").value(249.90));
        mockMvc.perform(get("/pedidos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].quantidade").value(3));

        mockMvc.perform(get("/clientes/1")).andExpect(status().isOk()).andExpect(jsonPath("$.nome").value("Ezequiel5202485"));
        mockMvc.perform(get("/produtos/1")).andExpect(status().isOk()).andExpect(jsonPath("$.estoque").value(true));
        mockMvc.perform(get("/pedidos/1")).andExpect(status().isOk()).andExpect(jsonPath("$.clienteId").value(1));

        mockMvc.perform(delete("/pedidos/1")).andExpect(status().isNoContent());
        mockMvc.perform(get("/pedidos/1")).andExpect(status().isNotFound());
    }
}
