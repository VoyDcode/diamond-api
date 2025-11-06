# Projeto Diamante API (Spring Boot)

API REST construída com Spring Boot que cumpre os requisitos de **Persistência com JPA**, **Validação**, **Paginação + Filtro + Ordenação** e **HATEOAS**.

> Tema diferente dos exemplos: catálogo de **gemas (diamantes)** com atributos como cor, pureza, corte, quilate e preço.

## Tecnologias
- Java 17
- Spring Boot 3.3.x (Web, Data JPA, Validation, HATEOAS)
- H2 (dev) e PostgreSQL (perfil `prod`)
- Maven

## Como executar (dev: H2)
```bash
mvn spring-boot:run
```
Acesse:
- API: `http://localhost:8080/api/gemstones`
- H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:diamonddb`)

## Consultas (paginação/ordenação/filtro)
- Paginação e ordenação usam `Pageable`: `?page=0&size=10&sort=preco,desc`
- Filtros suportados:
  - `q` (contém no nome)
  - `cor`, `pureza`, `corte`
  - `quilateMin`, `quilateMax`
  - `precoMin`, `precoMax`
  - `disponivel` (true/false)

Exemplos:
```
GET /api/gemstones?sort=preco,desc&size=5
GET /api/gemstones?q=princesa&cor=E&precoMin=10000&precoMax=60000
```

## Endpoints
- `GET /api/gemstones` → lista paginada com HATEOAS
- `GET /api/gemstones/{id}` → item com HATEOAS
- `POST /api/gemstones` → cria (validação JSR-380)
- `PUT /api/gemstones/{id}` → atualiza
- `PATCH /api/gemstones/{id}/status?disponivel=true|false` → alterna disponibilidade
- `DELETE /api/gemstones/{id}` → remove

## Produção (PostgreSQL)
Edite `src/main/resources/application-prod.properties` e rode com o profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

## Estrutura
```
src/main/java/com/diamond/diamondapi
├── DiamondApiApplication.java
├── domain
│   └── Gemstone.java
├── repository
│   ├── GemstoneRepository.java
│   └── GemstoneSpecifications.java
└── web
    ├── GemstoneController.java
    ├── GemstoneModelAssembler.java
    ├── ResourceNotFoundException.java
    └── ValidationExceptionHandler.java
```

## Teste rápido com cURL
```bash
curl -s http://localhost:8080/api/gemstones | jq
curl -s "http://localhost:8080/api/gemstones?sort=preco,desc&size=2" | jq
curl -s -X POST http://localhost:8080/api/gemstones -H "Content-Type: application/json" -d '{
  "nome":"Diamante Marquise","cor":"F","pureza":"VS1","corte":"Very Good",
  "quilate":0.8,"preco":22000,"certificacao":"GIA-55555","disponivel":true
}' | jq
```

## Observações
- Requisitos do PDF atendidos: JPA, validação, paginação/filtro/ordenação e HATEOAS.
- Tema é **diferente** do FinanceWalk usado em aula.
- Inclui `data.sql` com exemplos.
```
GET /api/gemstones/1
→ retorna links HATEOAS ("self", "gemstones")
```
