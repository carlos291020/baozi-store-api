# Baozi Store — API REST

Projeto acadêmico da disciplina Desenvolvimento Web Back-End (UNINTER).

## Tecnologias
- Java 17
- Spring Boot 3.4.5
- Spring Web, Spring Data JPA
- H2 (banco relacional em arquivo)
- Maven

## Executar
1. Instale JDK 17 ou superior e Maven.
2. Na pasta do projeto, execute: `mvn spring-boot:run`
3. A API ficará disponível em `http://localhost:8080`.
4. Console H2: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:file:./data/baozi`, usuário `sa`, senha em branco).

## Endpoints
Para cada recurso, há POST `/api/{recurso}`, GET `/api/{recurso}`, GET `/api/{recurso}/{id}` e DELETE `/api/{recurso}/{id}`.
Recursos: `clientes`, `produtos`, `pedidos`.

## Exemplos Postman (Body > raw > JSON)
### POST /api/clientes
```json
{"nome":"CarlosDanielLuizGomes5174258","clienteDesde":"2026-12-07"}
```
### POST /api/produtos
```json
{"nome":"Baozi tradicional","preco":8.50,"estoque":true}
```
### POST /api/pedidos
Use os IDs retornados pelos dois POSTs anteriores:
```json
{"clienteId":1,"produtoId":1,"quantidade":3}
```

## Observações
- Os IDs são gerados automaticamente pelo banco.
- Pedido armazena clienteId, produtoId e quantidade, conforme o modelo simplificado do enunciado.
- O endpoint de criação de pedido verifica se cliente e produto existem e se a quantidade é positiva.
- Execute os testes no Postman e capture telas reais para inserir no relatório. Não foram incluídas capturas simuladas.
