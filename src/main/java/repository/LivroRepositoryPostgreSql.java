package repository;

import config.DataBaseConfig;
import models.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroRepositoryPostgreSql implements LivroRepository {

    @Override
    public Livro cadastrarLivro(Livro livro) {
        try (Connection conn = DataBaseConfig.getGonnection()) {
            System.out.println("✅ Conexão OK!");

            createTableIfNotExists(conn);
            insertLivro(conn, livro);

            return livro;

        } catch (SQLException e) {
            System.err.println("Erro SQL: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    private static void createTableIfNotExists(Connection conn) throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS livro (
                  id BIGINT PRIMARY KEY,
                  titulo VARCHAR(60) NOT NULL,
                  autor VARCHAR(100) NOT NULL,
                  anopublicacao INT NOT NULL
                );
                """;
        try (Statement st = conn.createStatement()) {
            st.execute(sql);
        }
        System.out.println("📦 Tabela 'livro' pronta.");
    }


    private static void insertLivro(Connection conn, Livro livro) throws SQLException {
        String sql = "INSERT INTO livro (titulo, autor, anopublicacao) VALUES (?, ?, ?) RETURNING id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setInt(3, livro.getAnoPublicacao());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    long id = rs.getLong(1);
                    System.out.printf("👤 Inserido Livro: %s - %s Ano Publicação:%d com Id:%d%n",
                            livro.getTitulo(),
                            livro.getAutor(),
                            livro.getAnoPublicacao(),
                            id);

                    livro.setId(id);
                } else {
                    throw new SQLException("Falha ao obter ID gerado.");
                }
            }
        }
    }

    @Override
    public Livro findById(Long id) {
        try (Connection conn = DataBaseConfig.getGonnection()) {
            System.out.println("✅ Conexão OK!");
            return findById(conn, id);
        } catch (SQLException e) {
            System.err.println("Erro SQL: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }


    private static Livro findById(Connection conn, Long id) throws SQLException {
        String sql = " SELECT id, titulo, autor, anopublicacao FROM livro WHERE id = ? LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    long idLivro = rs.getLong("id");
                    String titulo = rs.getString("titulo");
                    String autor = rs.getString("autor");
                    int anoPublicacao = rs.getInt("anopublicacao");

                    return new Livro(idLivro, titulo, autor, anoPublicacao);
                }
            }
        }
        return null;
    }


    @Override
    public List<Livro> listAllLivros() {
        try (Connection conn = DataBaseConfig.getGonnection()) {
            System.out.println("✅ Conexão OK!");
            return listAllLivros(conn);
        } catch (SQLException e) {
            System.err.println("Erro SQL: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    private static List<Livro> listAllLivros(Connection conn) throws SQLException {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT id, titulo, autor, anopublicacao FROM livro ORDER BY id";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                long id = rs.getLong("id");
                String titulo = rs.getString("titulo");
                String autor = rs.getString("autor");
                int anopublicacao = rs.getInt("anopublicacao");

                livros.add(new Livro(id, titulo, autor, anopublicacao));
            }
        }
        return livros;
    }
}
