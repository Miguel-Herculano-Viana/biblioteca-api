# Biblioteca CloudTech – API REST

API REST em **Java 21 + Spring Boot 3** para gerenciar o acervo de livros da biblioteca da CloudTech Solutions.
Projeto da Situação de Aprendizagem de Backend, DevOps e Computação em Nuvem (SENAI Roberto Mange).

## Tecnologias

- Java 21, Spring Boot 3.3 (Web, Data JPA, Validation)
- Banco H2 em memória (os dados voltam ao estado inicial quando a aplicação reinicia)
- JUnit 5 + MockMvc (testes automatizados)
- Maven
- GitHub Actions (integração contínua)
- Docker + Railway (deploy)

## Como executar localmente

Requisitos: JDK 21 e Maven 3.9+.

```bash
git clone <URL-DO-REPOSITORIO>
cd biblioteca-api
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`.

## Como executar os testes

```bash
mvn test
```

## Endpoints

| Método | Endpoint | Funcionalidade |
|---|---|---|
| GET | `/` | Mensagem de boas-vindas |
| GET | `/livros` | Lista todos os livros |
| GET | `/livros/{id}` | Consulta um livro pelo ID |
| POST | `/livros/cadastrar` | Cadastra um novo livro (201) |
| PUT | `/livros/alterar/{id}` | Atualiza um livro (200) |
| GET | `/documentacao` | Lista os endpoints |

Detalhes e exemplos em [`docs/ENDPOINTS.md`](docs/ENDPOINTS.md).

## Estrutura do projeto

```
biblioteca-api/
├── src/main/java/br/com/cloudtech/biblioteca/
│   ├── model/        Livro.java
│   ├── repository/   LivroRepository.java
│   ├── controller/   HomeController.java, LivroController.java
│   └── config/       DataLoader.java
├── src/test/java/    BibliotecaApiTests.java (JUnit 5 + MockMvc)
├── .github/workflows/pipeline.yml   (CI)
├── Dockerfile
└── pom.xml
```

## Fluxo de versionamento

- `main`: versão estável (é a que vai para produção)
- `develop`: integração das funcionalidades
- `feature/*`: uma branch por funcionalidade (ex.: `feature/cadastro-livros`, `feature/testes`)
- Alterações entram na `develop` e na `main` por Pull Request.

## Integração contínua

O workflow `.github/workflows/pipeline.yml` roda a cada push/pull request em `main` e `develop`:
baixa o código, configura o Java 21, instala as dependências, compila, executa os testes e gera o `.jar`.

## Deploy

Publicado na plataforma **Railway** a partir deste repositório (build pelo `Dockerfile`).

URL pública: `https://<COLE-AQUI-A-URL-DO-RAILWAY>`
