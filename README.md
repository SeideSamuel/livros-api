# Livros API

API REST desenvolvida com Java e Spring Boot para gerenciamento de livros, permitindo operações CRUD completas com persistência de dados em MySQL.

## Tecnologias Utilizadas

- Java 26
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## Funcionalidades

- Cadastrar livros
- Listar todos os livros
- Buscar livro por ID
- Atualizar informações de um livro
- Remover livro

## Conceitos Aplicados

- REST APIs
- CRUD
- Injeção de Dependência
- Spring Data JPA
- Hibernate
- Persistência de Dados
- Repository Pattern
- ResponseEntity
- Optional
- Arquitetura Controller → Repository

## Estrutura do Projeto

```text
Controller
    ↓
Repository
    ↓
Hibernate
    ↓
MySQL
