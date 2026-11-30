# API REST – Baozi Store

Atividade prática da disciplina **Desenvolvimento Web Back-End** (UNINTER — Profa. Luciane Kanashiro, Me.).

- **Aluno:** Kauan Lucas Fernandes de Lima
- **RU:** 5200687

## Tecnologias Utilizadas
- Java 27
- Spring Boot 4.2.0
- Spring Data JPA
- Banco de dados relacional H2
- Postman

## Estrutura do Projeto (MVC)
- `com.baozistore.api.model` — Entidades JPA (`Cliente`, `Produto`, `Pedido`)
- `com.baozistore.api.repository` — Repositórios Spring Data JPA
- `com.baozistore.api.controller` — Endpoints REST (`/clientes`, `/produtos`, `/pedidos`)
- `docs/` — Diagrama de Caso de Uso UML, Collection do Postman, prints e documentação

## Como Executar
```bash
./mvnw spring-boot:run
```
No Windows (PowerShell):
```powershell
.\mvnw.cmd spring-boot:run
```

A API será iniciada em `http://localhost:8080` e o console do banco H2 ficará disponível em `http://localhost:8080/h2-console`.

## Endpoints Principais
| Recurso | Métodos |
| :--- | :--- |
| `/clientes` | `POST`, `GET`, `GET /{id}`, `PUT /{id}`, `DELETE /{id}` |
| `/produtos` | `POST`, `GET`, `GET /{id}`, `PUT /{id}`, `DELETE /{id}` |
| `/pedidos` | `POST`, `GET`, `GET /{id}`, `PUT /{id}`, `DELETE /{id}` |
