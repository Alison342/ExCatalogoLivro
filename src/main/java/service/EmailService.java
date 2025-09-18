package service;

public interface EmailService {
    void enviar(String destinatario, String assunto, String corpoHtml);
}
