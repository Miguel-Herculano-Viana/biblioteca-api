package br.com.cloudtech.biblioteca.repository;

import br.com.cloudtech.biblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acesso ao banco. O JpaRepository já traz findAll, findById, save, deleteById etc.
 */
public interface LivroRepository extends JpaRepository<Livro, Long> {
}
