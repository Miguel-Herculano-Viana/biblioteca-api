# Documentação dos endpoints – API Biblioteca CloudTech

Base URL local: `http://localhost:8080`

| Método | Endpoint | Funcionalidade | Resposta de sucesso |
|---|---|---|---|
| GET | `/` | Mensagem de boas-vindas | 200 OK |
| GET | `/livros` | Lista todos os livros | 200 OK |
| GET | `/livros/{id}` | Consulta um livro pelo ID | 200 OK (404 se não existir) |
| POST | `/livros/cadastrar` | Cadastra um novo livro | 201 Created (400 se faltar título/autor) |
| PUT | `/livros/alterar/{id}` | Atualiza um livro | 200 OK (404 se não existir) |
| GET | `/documentacao` | Lista os endpoints | 200 OK |

## Modelo do livro

```json
{
  "id": 1,
  "titulo": "Introdução à Programação",
  "autor": "João Silva",
  "editora": "Tech Books",
  "ano": 2022,
  "categoria": "Tecnologia",
  "status": "Disponível"
}
```

`status` aceita **Disponível** ou **Emprestado**. `titulo` e `autor` são obrigatórios.

## Exemplos

### GET /
```json
{ "mensagem": "Bem-vindo ao sistema de gerenciamento da Biblioteca CloudTech Solutions" }
```

### POST /livros/cadastrar (201)
```json
{
  "titulo": "Banco de Dados para Iniciantes",
  "autor": "Maria Souza",
  "editora": "EduTech",
  "ano": 2023,
  "categoria": "Informática",
  "status": "Disponível"
}
```

### PUT /livros/alterar/{id} (200)
```json
{
  "titulo": "Banco de Dados Essencial",
  "autor": "Maria Souza",
  "editora": "EduTech",
  "ano": 2024,
  "categoria": "Banco de Dados",
  "status": "Emprestado"
}
```

### GET /livros/{id} inexistente (404)
```json
{ "erro": "Livro não encontrado: 999999" }
```

### GET /documentacao
```json
{
  "endpoints": [
    "/",
    "/livros",
    "/livros/cadastrar",
    "/livros/alterar/{id}",
    "/livros/{id}",
    "/documentacao"
  ]
}
```
