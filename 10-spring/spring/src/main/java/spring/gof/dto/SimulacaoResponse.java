package spring.gof.dto;

import java.math.BigDecimal;
import spring.gof.strategy.EmprestimoStrategy.Modalidade;

public record SimulacaoResponse(
        String cliente, Modalidade modalidade, BigDecimal valorSolicitado,
        BigDecimal taxaJurosMensal, BigDecimal valorJuros, BigDecimal valorTotal,
        int quantidadeParcelas, BigDecimal valorParcela, BigDecimal limiteParcela,
        boolean dentroDoLimite) {}
