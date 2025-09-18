package controller;

import models.Livro;
import service.SmtpEmailService;

public class EmailController {

    private final SmtpEmailService emailService;

    public EmailController(SmtpEmailService emailService) {
        this.emailService = emailService;
    }

    public void enviarEmail(Livro livro) {

        try {
            String assunto = "Novo livro cadastrado: " + livro.getTitulo();

            StringBuilder corpoBuilder = new StringBuilder();
            corpoBuilder.append("<h2>Livro cadastrado com sucesso</h2>");
            corpoBuilder.append("<p><strong>Título:</strong> [tituloLivro]</p>");
            corpoBuilder.append("<p><strong>Autor:</strong> [autorLivro]</p>");
            corpoBuilder.append("<p><strong>Ano:</strong> [anoLivro]</p>");

            String corpoEmail = corpoBuilder.toString()
                    .replace("[tituloLivro]", livro.getTitulo())
                    .replace("[autorLivro]", livro.getAutor())
                    .replace("[anoLivro]", String.valueOf(livro.getAnoPublicacao()));

            emailService.enviar("alison.devicente11@gmail.com", assunto, corpoEmail);
        } catch (Exception e) {
            System.err.println("Falha ao enviar e-mail: " + e.getMessage());
        }
    }
}
