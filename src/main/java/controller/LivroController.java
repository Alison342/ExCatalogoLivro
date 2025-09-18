package controller;

import models.Livro;
import service.LivroService;

import java.util.Scanner;

public class LivroController {

    private final LivroService service;
    private final Scanner scan;

    public LivroController(LivroService service) {
        this.service = service;
        this.scan = new Scanner(System.in);
    }

    public Livro cadastrarLivro() {

        System.out.println("Título: ");
        String titulo = scan.next();

        System.out.println("Autor: ");
        String autor = scan.next();

        System.out.println("Ano da Publicação: ");
        int anoPublicacao = scan.nextInt();

        try {
            return service.cadastrarLivro(titulo, autor, anoPublicacao);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar o livro:\n " + e.getMessage());
        }
        return null;
    }

    public void findById() {
        System.out.println("ID: ");
        Long id = scan.nextLong();

        try {
            System.out.println(service.findById(id).toString());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao tentar encontrar o livro por ID:\n " + e.getMessage());
        }
    }

    public void listAllLivros() {
        try {
            service.listAllLivros().forEach(System.out::println);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao listar todos os livros:\n " + e.getMessage());
        }
    }
}
