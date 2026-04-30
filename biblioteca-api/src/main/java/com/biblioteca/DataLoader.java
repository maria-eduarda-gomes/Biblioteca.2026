package com.biblioteca;

import com.biblioteca.model.Autor;
import com.biblioteca.model.Livro;
import com.biblioteca.repository.AutorRepository;
import com.biblioteca.repository.LivroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final AutorRepository autorRepository;
    private final LivroRepository livroRepository;

    public DataLoader(AutorRepository autorRepository, LivroRepository livroRepository) {
        this.autorRepository = autorRepository;
        this.livroRepository = livroRepository;
    }

    @Override
    public void run(String... args) {
        Autor autor1 = autorRepository.save(new Autor("Machado de Assis", "Brasileiro"));
        Autor autor2 = autorRepository.save(new Autor("Clarice Lispector", "Brasileira"));

        livroRepository.save(new Livro("Dom Casmurro", "978-85-359-0277-5",
                1899, "Romance", autor1));
        livroRepository.save(new Livro("Memórias Póstumas de Brás Cubas", "978-85-359-0278-2",
                1881, "Romance", autor1));
        livroRepository.save(new Livro("A Hora da Estrela", "978-85-359-0279-9",
                1977, "Romance", autor2));
        livroRepository.save(new Livro("Perto do Coração Selvagem", "978-85-359-0280-5",
                1943, "Romance", autor2));
    }
}
