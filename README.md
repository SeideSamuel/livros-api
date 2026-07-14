# 📚 API REST para Gerenciamento de Livros

API REST desenvolvida com Java e Spring Boot para gerenciamento de livros, permitindo realizar operações de cadastro, consulta, atualização e remoção de registros.

## 🚀 Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Web
- Maven
- Postman

## 📋 Funcionalidades

- Listar todos os livros
- Buscar livro por ID
- Cadastrar um novo livro
- Atualizar informações de um livro
- Remover um livro
- Geração automática de IDs

## 🔗 Endpoints

| Método | Endpoint | Descrição |
|------|------|------|
| GET | /livros | Lista todos os livros |
| GET | /livros/{id} | Busca um livro pelo ID |
| POST | /livros | Adiciona um novo livro |
| PUT | /livros/{id} | Atualiza um livro existente |
| DELETE | /livros/{id} | Remove um livro |

## Exemplo de Requisição (POST)

```json
{
    "titulo": "Clean Code",
    "autor": "Robert C. Martin",
    "ano": 2008
}
