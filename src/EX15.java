import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EX15 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testes_db";
        String usuario = "root";
        String senha = "";

        String sql = "INSERT INTO clientes (nome, email) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, usuario, senha);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "Guilherme Santos");
            stmt.setString(2, "guilherme@email.com");

            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("Cliente inserido! Linhas afetadas: " + linhasAfetadas);

        } catch (SQLException e) {
            System.err.println("Erro ao inserir cliente: " + e.getMessage());
        }
    }
}