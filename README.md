# TP3 Banks Reactor

Aplicação Spring Boot reativa que consome a API BrasilAPI para obter informações sobre bancos brasileiros.

## Tecnologias

- Java 21
- Spring WebFlux (programação reativa)
- Spring Data R2DBC (PostgreSQL)
- WebClient
- Testcontainers
- Docker

## Endpoints

- `GET /api/banks` - Lista todos os bancos
- `GET /api/banks/{id}` - Busca banco por ID
- `GET /api/banks/code/{code}` - Busca banco por código
- `POST /api/banks/sync` - Sincroniza bancos da API BrasilAPI

## Como Executar

```bash
docker-compose up -d
```

## Testar

```bash
curl -X POST http://localhost:8080/api/banks/sync
curl http://localhost:8080/api/banks
```
