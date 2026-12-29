package spring.gof.dto;

import java.math.BigDecimal;
import spring.gof.strategy.EmprestimoStrategy.Modalidade;

public record SimulacaoRequest(BigDecimal valor, int parcelas, Modalidade modalidade) {}
