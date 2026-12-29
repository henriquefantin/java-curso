package spring.gof.strategy;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class EmprestimoConsignadoStrategy implements EmprestimoStrategy {
    @Override
    public Modalidade modalidade() {
        return Modalidade.CONSIGNADO;
    }

    @Override
    public BigDecimal taxaMensal() {
        return new BigDecimal("0.015");
    }

    @Override
    public BigDecimal limiteParcela(BigDecimal renda) {
        return renda.multiply(new BigDecimal("0.35"));
    }
}
