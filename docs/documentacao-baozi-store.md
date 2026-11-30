# Trabalho de Desenvolvimento Web Back-End
## API REST – Baozi Store

- **Instituição:** Centro Universitário Internacional – UNINTER
- **Disciplina:** Desenvolvimento Web Back-End
- **Professora:** Profa. Luciane Kanashiro, Me.
- **Aluno:** Kauan Lucas Fernandes de Lima
- **RU:** 5200687
- **Tecnologias:** Java 27, Spring Boot 4.2.0, Spring Data JPA, Banco de Dados H2, Postman

---

## 1. Descrição da Situação Fictícia (Estudo de Caso)

A **Baozi Store** é uma pequena loja local especializada na venda de **pão chinês (baozi)**. Para melhorar a organização do negócio, foi desenvolvido um sistema simples em formato de API REST para controlar clientes, produtos e pedidos.

Um cliente chamado **Kauan5200687** realizou seu cadastro no sistema. O produto vendido pela loja chama-se **Baozi Tradicional**, custa **R$ 12,50** por unidade e encontra-se disponível em estoque. Em um determinado momento, o cliente realizou um pedido de **5** unidades do produto.

O sistema registra o cliente, o produto comprado e a quantidade solicitada, facilitando o controle básico das vendas da loja.

### Resumo dos dados utilizados nos testes (Postman)
- **Cliente:** `nome = "Kauan5200687"`, `clienteDesde = "2026-11-30"`
- **Produto:** `nome = "Baozi Tradicional"`, `preco = 12.50`, `estoque = true`
- **Pedido:** `clienteId = 1`, `produtoId = 1`, `quantidade = 5`

---

## 2. Diagrama de Caso de Uso UML

O diagrama abaixo utiliza notação UML padrão, apresentando o ator principal (**Usuário da API**) e todos os casos de uso relacionados às operações CRUD de **Cliente**, **Produto** e **Pedido**:

![Diagrama de Caso de Uso UML - API REST Baozi Store](diagrama-caso-de-uso.png)

---

## 3. Especificação da API Desenvolvida

A API foi desenvolvida em **Java** com **Spring Boot** e **Spring Data JPA**, seguindo o padrão **MVC do Spring** (pacotes `model`, `repository` e `controller`), comunicação via **JSON** e persistência em banco de dados relacional **H2**.

### 3.1 Entidades e Campos

#### 1. `Cliente` (tabela `clientes`)
| Campo | Tipo | Obrigatório | Descrição |
| :--- | :--- | :---: | :--- |
| `id` | `Long` | Auto | Identificador único gerado automaticamente (chave primária) |
| `nome` | `String` | Sim | Nome do cliente (ex.: `Kauan5200687`) |
| `clienteDesde` | `LocalDate` | Sim* | Data de cadastro do cliente (*preenchida automaticamente com a data atual se omitida) |

#### 2. `Produto` (tabela `produtos`)
| Campo | Tipo | Obrigatório | Descrição |
| :--- | :--- | :---: | :--- |
| `id` | `Long` | Auto | Identificador único gerado automaticamente (chave primária) |
| `nome` | `String` | Sim | Nome do produto (ex.: `Baozi Tradicional`) |
| `preco` | `BigDecimal` | Sim | Preço unitário do produto (maior que zero) |
| `estoque` | `Boolean` | Sim | Indica se o produto está disponível em estoque (`true`/`false`) |

#### 3. `Pedido` (tabela `pedidos`)
| Campo | Tipo | Obrigatório | Descrição |
| :--- | :--- | :---: | :--- |
| `id` | `Long` | Auto | Identificador único gerado automaticamente (chave primária) |
| `clienteId` | `Long` | Sim | Chave estrangeira referenciando o `id` de `Cliente` |
| `produtoId` | `Long` | Sim | Chave estrangeira referenciando o `id` de `Produto` |
| `quantidade` | `Integer` | Sim | Quantidade de unidades compradas (mínimo 1) |

### 3.2 Endpoints Implementados

#### Clientes (`/clientes`)
| Método | Endpoint | Descrição | Retorno Esperado |
| :---: | :--- | :--- | :--- |
| `POST` | `/clientes` | Cadastra um novo cliente | `201 Created` (JSON do cliente) |
| `GET` | `/clientes` | Lista todos os clientes cadastrados | `200 OK` (lista JSON) |
| `GET` | `/clientes/{id}` | Consulta um cliente específico pelo ID | `200 OK` ou `404 Not Found` |
| `PUT` | `/clientes/{id}` | Atualiza os dados de um cliente existente *(opcional)* | `200 OK` ou `404 Not Found` |
| `DELETE` | `/clientes/{id}` | Remove um cliente pelo ID | `204 No Content`, `404` ou `409 Conflict` |

#### Produtos (`/produtos`)
| Método | Endpoint | Descrição | Retorno Esperado |
| :---: | :--- | :--- | :--- |
| `POST` | `/produtos` | Cadastra um novo produto | `201 Created` (JSON do produto) |
| `GET` | `/produtos` | Lista todos os produtos cadastrados | `200 OK` (lista JSON) |
| `GET` | `/produtos/{id}` | Consulta um produto específico pelo ID | `200 OK` ou `404 Not Found` |
| `PUT` | `/produtos/{id}` | Atualiza os dados de um produto existente *(opcional)* | `200 OK` ou `404 Not Found` |
| `DELETE` | `/produtos/{id}` | Remove um produto pelo ID | `204 No Content`, `404` ou `409 Conflict` |

#### Pedidos (`/pedidos`)
| Método | Endpoint | Descrição | Retorno Esperado |
| :---: | :--- | :--- | :--- |
| `POST` | `/pedidos` | Registra um novo pedido validando cliente e produto | `201 Created` ou `404 Not Found` |
| `GET` | `/pedidos` | Lista todos os pedidos registrados | `200 OK` (lista JSON) |
| `GET` | `/pedidos/{id}` | Consulta um pedido específico pelo ID | `200 OK` ou `404 Not Found` |
| `PUT` | `/pedidos/{id}` | Atualiza um pedido existente *(opcional)* | `200 OK` ou `404 Not Found` |
| `DELETE` | `/pedidos/{id}` | Remove um pedido pelo ID | `204 No Content` ou `404 Not Found` |

---

## 4. Testes no Postman (Prints Obrigatórios)

> **Importante:** Insira abaixo as capturas de tela reais do Postman mostrando a URL, o método HTTP, o corpo JSON enviado/retornado e o código de status HTTP, utilizando os mesmos dados da Seção 1 (`Kauan5200687`, `Baozi Tradicional` e `5` unidades).

### 4.1 POST – Criar Cliente (`POST http://localhost:8080/clientes`)
![POST /clientes](prints/01-post-cliente.png)

### 4.2 POST – Criar Produto (`POST http://localhost:8080/produtos`)
![POST /produtos](prints/02-post-produto.png)

### 4.3 POST – Criar Pedido (`POST http://localhost:8080/pedidos`)
![POST /pedidos](prints/03-post-pedido.png)

### 4.4 GET – Listagem Geral das Entidades
![GET /clientes](prints/04-get-clientes.jpg)
![GET /produtos](prints/05-get-produtos.jpg)
![GET /pedidos](prints/06-get-pedidos.png)

### 4.5 GET – Consulta por ID
![GET /clientes/1](prints/07-get-cliente-id.jpg)
![GET /produtos/1](prints/08-get-produto-id.png)
![GET /pedidos/2](prints/09-get-pedido-id.png)

### 4.6 DELETE – Exclusão por ID
![DELETE /pedidos/2](prints/10-delete-pedido.png)

---

## 5. Link do Repositório (Código-Fonte)

- **GitHub:** https://github.com/KauanLucasFL/api-baozi
