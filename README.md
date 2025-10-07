# Pizzaria REST (Java Spring Boot)

Projeto mínimo para **Pizzaria REST** com CRUD completo para Pizzas.
Este projeto usa **H2** para testes locais e está pronto para ser alterado para **Azure SQL**.

## Endpoints principais
- GET  /api/pizzas
- GET  /api/pizzas/{id}
- POST /api/pizzas
- PUT  /api/pizzas/{id}
- DELETE /api/pizzas/{id}

## Rodando localmente (H2)
1. Requisitos: Java 17+, Maven
2. Build e run:
```bash
mvn spring-boot:run
```
3. Swagger UI: `http://localhost:8080/swagger-ui.html` ou `http://localhost:8080/swagger-ui/index.html`
4. H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:pizzaria`, user `sa`, sem senha)

## Mudando para Azure SQL
1. Crie uma instância de Azure SQL e configure as credenciais.
2. Atualize `src/main/resources/application.properties` ou crie um `application-azure.properties` com as configurações de conexão (veja comentário no arquivo).
3. Ajuste o usuário para `<user>@<server>` conforme exigido pelo Azure SQL.

## Observações
- Dependência `mssql-jdbc` já incluída; apenas configure a URL/credenciais.
- Este projeto inclui `springdoc-openapi` para documentação Swagger.
