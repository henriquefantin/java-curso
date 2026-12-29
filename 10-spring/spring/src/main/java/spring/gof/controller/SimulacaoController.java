package spring.gof.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import spring.gof.dto.SimulacaoRequest;
import spring.gof.dto.SimulacaoResponse;
import spring.gof.service.SimulacaoService;

@RestController
public class SimulacaoController {
    private final SimulacaoService service;

    public SimulacaoController(SimulacaoService service) {
        this.service = service;
    }

    @PostMapping("/clientes/{id}/simulacoes")
    public SimulacaoResponse simular(@PathVariable("id") Long id, @RequestBody SimulacaoRequest pedido) {
        return service.simular(id, pedido);
    }
}
