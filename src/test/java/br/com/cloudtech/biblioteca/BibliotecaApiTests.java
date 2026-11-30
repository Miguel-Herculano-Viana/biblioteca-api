package br.com.cloudtech.biblioteca;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import br.com.cloudtech.biblioteca.model.Livro;
import br.com.cloudtech.biblioteca.repository.LivroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Testes automatizados (JUnit 5 + MockMvc) dos endpoints da API.
 * O MockMvc simula as requisições HTTP sem precisar subir o servidor.
 */
@SpringBootTest
@AutoConfigureMockMvc
class BibliotecaApiTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private LivroRepository repository;

    private Livro livroSalvo;

    @BeforeEach
    void prepararBanco() {
        repository.deleteAll();
        livroSalvo = repository.save(new Livro("Redes de Computadores", "Carlos Mendes", "Net Books", 2021, "Redes", "Disponível"));
        repository.save(new Livro("Introdução à Programação", "João Silva", "Tech Books", 2022, "Tecnologia", "Disponível"));
    }

    // 1. Página inicial
    @Test
    void paginaInicialDeveRetornar200() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mensagem").exists());
    }

    // 2. Listagem de livros
    @Test
    void listagemDeLivrosDeveRetornarListaE200() throws Exception {
        mockMvc.perform(get("/livros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].titulo").exists());
    }

    // 3. Cadastro
    @Test
    void cadastroDeLivroDeveRetornar201() throws Exception {
        String json = """
                {
                  "titulo": "Banco de Dados para Iniciantes",
                  "autor": "Maria Souza",
                  "editora": "EduTech",
                  "ano": 2023,
                  "categoria": "Informática",
                  "status": "Disponível"
                }
                """;

        mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.titulo").value("Banco de Dados para Iniciantes"));
    }

    // 4. Consulta por ID
    @Test
    void consultaPorIdDeveRetornarOLivroSolicitado() throws Exception {
        mockMvc.perform(get("/livros/" + livroSalvo.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(livroSalvo.getId().intValue()))
                .andExpect(jsonPath("$.titulo").value("Redes de Computadores"));
    }

    // 5. Atualização
    @Test
    void atualizacaoDeLivroDeveAtualizarOsDados() throws Exception {
        String json = """
                {
                  "titulo": "Banco de Dados Essencial",
                  "autor": "Maria Souza",
                  "editora": "EduTech",
                  "ano": 2024,
                  "categoria": "Banco de Dados",
                  "status": "Emprestado"
                }
                """;

        mockMvc.perform(put("/livros/alterar/" + livroSalvo.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Banco de Dados Essencial"))
                .andExpect(jsonPath("$.status").value("Emprestado"));
    }

    // 6. Livro inexistente
    @Test
    void consultaDeIdInexistenteDeveRetornar404() throws Exception {
        mockMvc.perform(get("/livros/999999"))
                .andExpect(status().isNotFound());
    }

    // 7. Documentação
    @Test
    void documentacaoDeveRetornarOsEndpoints() throws Exception {
        mockMvc.perform(get("/documentacao"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.endpoints", hasSize(6)));
    }

    // Extra: validação (título em branco)
    @Test
    void cadastroSemTituloDeveRetornar400() throws Exception {
        String json = """
                { "titulo": "", "autor": "Maria Souza" }
                """;

        mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }
}
