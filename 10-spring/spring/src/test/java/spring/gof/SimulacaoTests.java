package spring.gof;

import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;
import spring.gof.model.Cliente;
import spring.gof.model.ClienteRepository;
import spring.gof.strategy.EmprestimoStrategy;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Transactional
class SimulacaoTests {
    @Autowired WebApplicationContext context;
    @Autowired ClienteRepository clientes;
    MockMvc mvc;

    @BeforeEach
    void configurar() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    Long cadastrar(String renda) {
        Cliente cliente = new Cliente();
        cliente.setNome("Ana");
        if (renda != null) cliente.setRendaMensal(new BigDecimal(renda));
        return clientes.save(cliente).getId();
    }

    ResultActions simular(Long id, String modalidade, int parcelas) throws Exception {
        return mvc.perform(post("/clientes/{id}/simulacoes", id).contentType("application/json")
                .content("""
                    {"valor":10000,"parcelas":%d,"modalidade":"%s"}
                    """.formatted(parcelas, modalidade)));
    }

    @Test
    void aplicaRegrasPorModalidade() throws Exception {
        Long id = cadastrar("4000");
        simular(id, "PESSOAL", 10).andExpect(status().isOk())
                .andExpect(jsonPath("$.valorParcela").value(1300.0))
                .andExpect(jsonPath("$.limiteParcela").value(1200.0))
                .andExpect(jsonPath("$.dentroDoLimite").value(false));
        simular(id, "CONSIGNADO", 10).andExpect(status().isOk())
                .andExpect(jsonPath("$.valorParcela").value(1150.0))
                .andExpect(jsonPath("$.limiteParcela").value(1400.0))
                .andExpect(jsonPath("$.dentroDoLimite").value(true));
    }

    @Test
    void aceitaParcelaNoLimite() throws Exception {
        simular(cadastrar("9333.34"), "PESSOAL", 4).andExpect(jsonPath("$.dentroDoLimite").value(true));
    }

    @Test
    void rejeitaDadosInvalidos() throws Exception {
        simular(-1L, "PESSOAL", 10).andExpect(status().isNotFound());
        simular(cadastrar(null), "PESSOAL", 10).andExpect(status().isBadRequest());
        simular(cadastrar("5000"), "PESSOAL", 0).andExpect(status().isBadRequest());
    }

    @Test
    void reutilizaCadaEstrategiaNoContexto() {
        var beans = context.getBeansOfType(EmprestimoStrategy.class);
        assertEquals(2, beans.size());
        beans.forEach((nome, instancia) -> assertSame(instancia, context.getBean(nome)));
    }
}
