package service;

import models.Livro;
import repository.LivroRepository;

import java.util.List;

public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro cadastrarLivro(String titulo, String autor, int anoPublicacao) {
        Livro livro = new Livro();
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setAnoPublicacao(anoPublicacao);

        livro = livroRepository.cadastrarLivro(livro);

        return livro;
    }

    public Livro findById(Long id) {
        Livro livro = livroRepository.findById(id);
        if (livro == null) {
            throw new IllegalArgumentException("Livro não encontrado!");
        }
        return livro;
    }

    public List<Livro> listAllLivros() {
        return livroRepository.listAllLivros();
    }
}
