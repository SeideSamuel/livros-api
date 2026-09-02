# Livros API 📚

API REST desenvolvida com Spring Boot para gerenciamento de livros, permitindo operações completas de CRUD, persistência em banco de dados MySQL, validações de regras de negócio e tratamento global de exceções.

## Sobre o projeto

Este projeto foi desenvolvido com o objetivo de aprofundar conhecimentos em desenvolvimento Back-end com Java e Spring Boot, aplicando conceitos utilizados em aplicações reais, como:

- Arquitetura em camadas (Controller, Service e Repository)
- Persistência de dados com JPA/Hibernate
- Banco de dados MySQL
- Tratamento de exceções personalizadas
- Validações de regras de negócio
- Consumo e testes de endpoints utilizando Postman
- Versionamento com Git e GitHub

---

## Tecnologias utilizadas

- Java 26
- Spring Boot 3
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Git
- GitHub
- Postman

---

## Funcionalidades

### CRUD de Livros

- Cadastrar livro
- Listar todos os livros
- Buscar livro por ID
- Atualizar livro
- Remover livro

### Regras de negócio

- Título não pode ser vazio.
- Autor não pode ser vazio.
- Ano do livro deve ser maior ou igual a 1450.
- Não é permitido cadastrar livros com títulos duplicados.

### Tratamento de exceções

A API possui tratamento global de exceções utilizando:

- `@ControllerAdvice`
- `@ExceptionHandler`

Exemplos:

- Livro não encontrado
- Livro já cadastrado
- Dados inválidos

---

## Estrutura do projeto

```text
src/main/java
│
├── controller
│   └── LivroController
│
├── service
│   └── LivroService
│
├── repository
│   └── LivroRepository
│
├── model
│   └── Livro
│
└── exceptions
    ├── LivroNaoEncontradoException
    ├── LivroJaExisteException
    ├── LivroInvalidoException
    └── GlobalExceptionHandler
```

---

## Endpoints

| Método | Endpoint | Descrição |
|------|------|------|
| GET | `/livros` | Lista todos os livros |
| GET | `/livros/{id}` | Busca um livro por ID |
| POST | `/livros` | Cadastra um novo livro |
| PUT | `/livros/{id}` | Atualiza um livro |
| DELETE | `/livros/{id}` | Remove um livro |

---

## Exemplo de requisição

### POST `/livros`

```json
{
    "titulo": "Spring Boot",
    "autor": "Samuel Seidel",
    "ano": 2026
}
```

### Resposta

```json
{
    "id": 1,
    "titulo": "Spring Boot",
    "autor": "Samuel Seidel",
    "ano": 2026
}
```

---

## Exemplo de erro

### Livro não encontrado

```text
404 Not Found

Livro não encontrado.
```

### Livro duplicado

```text
400 Bad Request

Livro já cadastrado.
```

---

## Objetivo

Este projeto faz parte da minha jornada de aprendizado em desenvolvimento Back-end, buscando aplicar boas práticas de desenvolvimento e consolidar conhecimentos em Java, Spring Boot e bancos de dados relacionais.

---

## Autor

### Samuel Seidel

- Estudante de Análise e Desenvolvimento de Sistemas
- Focado em desenvolvimento Back-end com Java
- Em busca da primeira oportunidade como Desenvolvedor Java

### Contato

- LinkedIn: https://www.linkedin.com/in/samuel-marques-seidel-470491320/
- GitHub: https://github.com/SeideSamuel
