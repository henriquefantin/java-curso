package spring.gof.strategy;

import java.math.BigDecimal;

public interface EmprestimoStrategy {
    enum Modalidade { PESSOAL, CONSIGNADO }

    Modalidade modalidade();
    BigDecimal taxaMensal();
    BigDecimal limiteParcela(BigDecimal renda);
}
