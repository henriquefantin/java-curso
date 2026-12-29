# Java Curso

Projetos e exercicios de estudo em Java. Cada projeto tem sua propria pasta `src` e deve ser aberto e executado separadamente no IntelliJ IDEA.

| Pasta | Conteudo |
| --- | --- |
| `01-fundamentos` | Primeiro programa, numeros, enums e introducao a records |
| `02-orientacao-a-objetos` | Classes, heranca, polimorfismo, interfaces e records |
| `03-estruturas-e-texto` | Arrays, mapas, conjuntos e strings |
| `04-programacao-funcional` | Interfaces funcionais e API de Streams |
| `05-generics` | Tipos genericos e DAOs |
| `06-datas-e-horas` | Date, Calendar e API java.time |
| `07-concorrencia` | Threads, Runnable e filas concorrentes |
| `08-excecoes` | Exceptions e tratamento de erros |
| `09-annotations` | Annotations em runtime, Reflection e Annotation Processor (Gradle) |
| [`10-spring`](10-spring/spring/) | Simulador de crédito pessoal e consignado com Spring Boot, Spring Data JPA, H2 e OpenFeign |
| `Teste` | Exercicio ByteBank: deposito, saque e validacoes |
| `Exercícios` | Enunciados em Markdown |

Use JDK 21 para compilar os exemplos. Os projetos em `09-annotations` e `10-spring` usam Gradle e a estrutura `src/main/java`; abra cada projeto pelo seu `settings.gradle.kts`. Abra a pasta do projeto desejado, marque `src` como pasta de fontes (se necessario) e execute sua classe `Main`.

## Projetos Gradle

- `09-annotations/Annotations`: annotations em runtime e serializacao via Reflection.
- `09-annotations/annotation-processor`: geracao de `PersonBuilder` durante a compilacao, com os modulos `annotation`, `processor` e `sample`.
- [Simulador de crédito](10-spring/spring/) — evolução do [laboratório da DIO](https://github.com/digitalinnovationone/lab-padroes-projeto-spring). A API usa Strategy para aplicar taxas e limites por modalidade. O README do módulo mostra como comparar as parcelas para o mesmo cliente.
