package spring.gof.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import spring.gof.dto.SimulacaoRequest;
import spring.gof.dto.SimulacaoResponse;
import spring.gof.model.ClienteRepository;
import spring.gof.strategy.EmprestimoStrategy;
import spring.gof.strategy.EmprestimoStrategy.Modalidade;

@Service
public class SimulacaoService {
    private final ClienteRepository clientes;
    private final Map<Modalidade, EmprestimoStrategy> estrategias;

    public SimulacaoService(ClienteRepository clientes, List<EmprestimoStrategy> estrategias) {
        this.clientes = clientes;
        this.estrategias = estrategias.stream().collect(
                Collectors.toUnmodifiableMap(EmprestimoStrategy::modalidade, Function.identity()));
    }

    public SimulacaoResponse simular(Long id, SimulacaoRequest pedido) {
        BigDecimal valor = pedido.valor();
        if (valor == null || valor.signum() <= 0 || valor.stripTrailingZeros().scale() > 2
                || pedido.parcelas() <= 0 || pedido.modalidade() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados da simulação inválidos");
        }

        var cliente = clientes.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
        BigDecimal renda = cliente.getRendaMensal();
        if (renda == null || renda.signum() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe uma renda mensal positiva");
        }

        EmprestimoStrategy estrategia = estrategias.get(pedido.modalidade());
        BigDecimal meses = BigDecimal.valueOf(pedido.parcelas());
        BigDecimal taxa = estrategia.taxaMensal();
        BigDecimal juros = valor.multiply(taxa).multiply(meses).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = valor.add(juros);
        BigDecimal parcela = total.divide(meses, 2, RoundingMode.HALF_UP);
        BigDecimal limite = estrategia.limiteParcela(renda).setScale(2, RoundingMode.DOWN);

        return new SimulacaoResponse(cliente.getNome(), pedido.modalidade(), valor, taxa, juros,
                total, pedido.parcelas(), parcela, limite, parcela.compareTo(limite) <= 0);
    }
}
