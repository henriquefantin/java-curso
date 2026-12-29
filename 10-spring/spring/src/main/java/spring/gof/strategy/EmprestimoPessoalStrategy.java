package spring.gof.strategy;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class EmprestimoPessoalStrategy implements EmprestimoStrategy {
    @Override
    public Modalidade modalidade() {
        return Modalidade.PESSOAL;
    }

    @Override
    public BigDecimal taxaMensal() {
        return new BigDecimal("0.03");
    }

    @Override
    public BigDecimal limiteParcela(BigDecimal renda) {
        return renda.multiply(new BigDecimal("0.30"));
    }
}
