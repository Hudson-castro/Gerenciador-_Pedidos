# Gerenciador de Pedidos API

API desenvolvida em Java com Spring Boot para gerenciamento de pedidos, produtos e categorias utilizando JPA e PostgreSQL.

Projeto criado com objetivo de praticar desenvolvimento backend, persistência de dados e organização de uma aplicação utilizando o ecossistema Spring.

## 🚀 Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- DBeaver

## 📌 Funcionalidades

- Cadastro de produtos
- Cadastro de categorias
- Cadastro de pedidos
- Persistência dos dados no banco PostgreSQL
- Integração com Spring Data JPA

## 🏗️ Estrutura do projeto

```
src/main/java
│
├── model          # Entidades do sistema
├── repository     # Interfaces de acesso ao banco
├── principal      # Classe para execução dos testes
└── PedidosApplication.java
```

## ⚙️ Configuração do banco de dados

Crie um banco PostgreSQL:

```sql
CREATE DATABASE gerenciador_pedidos;
```

Configure o arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gerenciador_pedidos
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## ▶️ Executando o projeto

Clone o repositório:

```bash
git clone URL_DO_REPOSITORIO
```

Entre na pasta:

```bash
cd gerenciador-pedidos
```

Execute:

```bash
mvn spring-boot:run
```

## 📚 Objetivo do projeto

Projeto desenvolvido para estudos de backend Java, aplicando conceitos de:

- Programação Orientada a Objetos
- Spring Boot
- Injeção de dependências
- JPA/Hibernate
- Banco de dados relacional

## 👨‍💻 Autor

Hudson Castro

Desenvolvedor Backend Java em formação.