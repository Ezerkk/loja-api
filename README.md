# API REST - ByteStore

Projeto da atividade prática da disciplina de Desenvolvimento Web Back-End (UNINTER).

API REST desenvolvida com Java, Spring Boot, Spring Data JPA e banco de dados embarcado H2 para cadastro de clientes, produtos e pedidos de uma loja de periféricos.

## Tecnologias

- Java 17+
- Spring Boot 3.5
- Spring Data JPA
- Banco de dados H2
- Maven

## Estrutura do projeto

- `com.uninter.loja.model`: entidades JPA (`Cliente`, `Produto` e `Pedido`)
- `com.uninter.loja.repository`: interfaces `JpaRepository`
- `com.uninter.loja.controller`: endpoints REST das entidades

## Como executar

Na pasta do projeto, execute:

```bash
./mvnw spring-boot:run
```

No Windows (PowerShell ou CMD):

```powershell
.\mvnw.cmd spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.

Console do banco H2: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:file:./data/exemplo`
- User Name: `sa`
- Password: `senha123`

## Endpoints

### Clientes (`/clientes`)
- `POST /clientes` - cadastra um cliente
- `GET /clientes` - lista todos os clientes
- `GET /clientes/{id}` - busca um cliente por ID
- `PUT /clientes/{id}` - atualiza um cliente
- `DELETE /clientes/{id}` - remove um cliente

### Produtos (`/produtos`)
- `POST /produtos` - cadastra um produto
- `GET /produtos` - lista todos os produtos
- `GET /produtos/{id}` - busca um produto por ID
- `PUT /produtos/{id}` - atualiza um produto
- `DELETE /produtos/{id}` - remove um produto

### Pedidos (`/pedidos`)
- `POST /pedidos` - registra um pedido
- `GET /pedidos` - lista todos os pedidos
- `GET /pedidos/{id}` - busca um pedido por ID
- `PUT /pedidos/{id}` - atualiza um pedido
- `DELETE /pedidos/{id}` - remove um pedido
