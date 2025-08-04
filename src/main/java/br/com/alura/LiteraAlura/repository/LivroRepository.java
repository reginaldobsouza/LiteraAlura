package br.com.alura.LiteraAlura.repository;

import br.com.alura.LiteraAlura.model.Idioma;
import br.com.alura.LiteraAlura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByIdioma(Idioma idioma);

    Optional<Livro> findByTituloContainingIgnoreCase(String titulo);
}