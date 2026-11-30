package br.com.cloudtech.biblioteca.config;

import br.com.cloudtech.biblioteca.model.Livro;
import br.com.cloudtech.biblioteca.repository.LivroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Carrega alguns livros de exemplo ao iniciar, para a API já ter o que listar.
 */
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner carregarLivros(LivroRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Livro("Introdução à Programação", "João Silva", "Tech Books", 2022, "Tecnologia", "Disponível"));
                repository.save(new Livro("Redes de Computadores", "Carlos Mendes", "Net Books", 2021, "Redes", "Disponível"));
            }
        };
    }
}
