package br.com.cloudtech.biblioteca.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import br.com.cloudtech.biblioteca.model.Livro;
import br.com.cloudtech.biblioteca.repository.LivroRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository repository;

    public LivroController(LivroRepository repository) {
        this.repository = repository;
    }

    /** GET /livros : lista todos os livros. */
    @GetMapping
    public List<Livro> listar() {
        return repository.findAll();
    }

    /** GET /livros/{id} : consulta um livro pelo ID (404 se não existir). */
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Optional<Livro> livro = repository.findById(id);
        if (livro.isEmpty()) {
            return naoEncontrado(id);
        }
        return ResponseEntity.ok(livro.get());
    }

    /** POST /livros/cadastrar : cadastra um novo livro (201 Created). */
    @PostMapping("/cadastrar")
    public ResponseEntity<Livro> cadastrar(@Valid @RequestBody Livro livro) {
        livro.setId(null); // garante que será um cadastro novo
        Livro salvo = repository.save(livro);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    /** PUT /livros/alterar/{id} : atualiza um livro existente (200 OK ou 404). */
    @PutMapping("/alterar/{id}")
    public ResponseEntity<?> alterar(@PathVariable Long id, @Valid @RequestBody Livro dados) {
        Optional<Livro> existente = repository.findById(id);
        if (existente.isEmpty()) {
            return naoEncontrado(id);
        }
        Livro livro = existente.get();
        livro.setTitulo(dados.getTitulo());
        livro.setAutor(dados.getAutor());
        livro.setEditora(dados.getEditora());
        livro.setAno(dados.getAno());
        livro.setCategoria(dados.getCategoria());
        livro.setStatus(dados.getStatus());
        return ResponseEntity.ok(repository.save(livro));
    }

    private ResponseEntity<?> naoEncontrado(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro", "Livro não encontrado: " + id));
    }
}
