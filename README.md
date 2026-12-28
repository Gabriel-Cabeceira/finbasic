# FinBasic

API simples de gestão financeira, criada para o Desafio de Projeto de Design Patterns da DIO.

## Tecnologias
Java 21, Spring Boot, Spring Data JPA, H2, Validation e Swagger.

## Padrões de projeto utilizados
- **Singleton:** beans do Spring, com uma instância por contêiner.
- **Strategy:** regras de saldo para receita e despesa.
- **Facade:** `FinanceiroFacade` simplifica o fluxo para o controller.
- **Observer:** um listener alerta quando o saldo fica negativo.

## Endpoints
- `POST /transacoes`: registra uma transação
- `GET /transacoes`: lista as transações
- `GET /saldo`: consulta o saldo

## Como executar
Execute a classe `FinBasicApplication` e acesse
http://localhost:8080/swagger-ui.html