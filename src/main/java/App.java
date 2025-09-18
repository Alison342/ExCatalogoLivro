import controller.EmailController;
import controller.LivroController;
import models.Livro;
import repository.LivroRepository;
import repository.LivroRepositoryPostgreSql;
import service.LivroService;
import service.SmtpEmailService;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        final String host = "sandbox.smtp.mailtrap.io";
        final String user = "dfd19d05d7e109";
        final String pass = "9ba9e81eb58b03";

        SmtpEmailService emailService = new SmtpEmailService(host, user, pass);
        EmailController emailController = new EmailController(emailService);

        LivroRepository repository = new LivroRepositoryPostgreSql();
        LivroService livroService = new LivroService(repository);
        LivroController livroController = new LivroController(livroService);

        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("(1) - Cadastrar Livro");
            System.out.println("(2) - Ver Livro");
            System.out.println("(3) - Listar todos os Livros");
            System.out.println("(0) - SAIR");
            System.out.println("Opção: ");

            int op = scan.nextInt();

            switch (op) {
                case 1 -> {
                    Livro livro = livroController.cadastrarLivro();
                    emailController.enviarEmail(livro);
                }
                case 2 -> livroController.findById();
                case 3 -> livroController.listAllLivros();
                case 0 -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }
}
