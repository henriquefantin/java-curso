# Simulador de crédito com Spring

Evolução do [laboratório de padrões de projeto da DIO](https://github.com/digitalinnovationone/lab-padroes-projeto-spring). O cadastro com ViaCEP ganhou o campo `rendaMensal` e uma operação para comparar duas modalidades de crédito. As regras são fictícias. A simulação não é salva e não representa aprovação de crédito.

## Executar com Java 21

Na pasta deste README, inicie a API pelo PowerShell.

```powershell
.\gradlew.bat bootRun
```

Em outro terminal, cadastre um cliente e use o ID retornado. A consulta de um CEP novo exige acesso ao ViaCEP.

```powershell
$url = "http://localhost:8080/clientes"
$cliente = Invoke-RestMethod -Method Post -Uri $url -ContentType application/json -Body '{"nome":"Ana","rendaMensal":4000,"endereco":{"cep":"01001000"}}'
foreach ($tipo in "PESSOAL", "CONSIGNADO") {
    $pedido = @{ valor = 10000; parcelas = 10; modalidade = $tipo } | ConvertTo-Json
    Invoke-RestMethod -Method Post -Uri "$url/$($cliente.id)/simulacoes" -ContentType application/json -Body $pedido
}
```

## Resultado esperado

Para um cliente com renda de R$ 4.000, o exemplo simula R$ 10.000 em 10 parcelas. Só o consignado fica dentro do limite de renda.

| Modalidade | Juros ao mês | Limite da renda | Parcela estimada | Limite mensal | Dentro do limite |
| --- | ---: | ---: | ---: | ---: | --- |
| PESSOAL | 3% | 30% | R$ 1.300 | R$ 1.200 | Não |
| CONSIGNADO | 1,5% | 35% | R$ 1.150 | R$ 1.400 | Sim |

O cálculo usa juros simples. Multiplicamos o valor pela taxa mensal e pelo número de meses. Somamos os juros ao valor e dividimos pelo número de parcelas. Juros e parcela são arredondados ao centavo mais próximo, com empate para cima. O limite é truncado em centavos. A parcela pode ser igual ao limite. A estimativa não distribui diferenças de centavos entre parcelas.

`POST /clientes/{id}/simulacoes` retorna 404 para cliente inexistente. Informe modalidade, valor positivo com até duas casas decimais e quantidade positiva de parcelas. Dados inválidos ou renda ausente ou não positiva retornam 400.

## Padrões de projeto

O [serviço de simulação](src/main/java/spring/gof/service/SimulacaoService.java) recebe as [estratégias de crédito](src/main/java/spring/gof/strategy/) e monta um mapa por modalidade. A cada pedido, o serviço consulta esse mapa pelo valor de `modalidade`.

- **Strategy** — cada implementação de `EmprestimoStrategy` define sua taxa e calcula o limite da parcela.
- **Singleton** — o escopo padrão do Spring mantém uma instância de cada bean por contexto. Os dados do cliente e os resultados ficam em variáveis locais de cada chamada.
- **Facade** — o cadastro original encapsula a consulta ao ViaCEP e a persistência do endereço e do cliente.
