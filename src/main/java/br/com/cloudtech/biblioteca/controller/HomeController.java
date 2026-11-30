package br.com.cloudtech.biblioteca.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    /** GET / : mensagem de boas-vindas. */
    @GetMapping("/")
    public Map<String, String> paginaInicial() {
        return Map.of("mensagem", "Bem-vindo ao sistema de gerenciamento da Biblioteca CloudTech Solutions");
    }

    /** GET /documentacao : lista os endpoints disponíveis. */
    @GetMapping("/documentacao")
    public Map<String, List<String>> documentacao() {
        return Map.of("endpoints", List.of(
                "/",
                "/livros",
                "/livros/cadastrar",
                "/livros/alterar/{id}",
                "/livros/{id}",
                "/documentacao"));
    }
}
