package repository;

import models.Livro;

import java.util.List;

public interface LivroRepository {
    Livro cadastrarLivro(Livro livro);

    Livro findById(Long id);

    List<Livro> listAllLivros();
}
