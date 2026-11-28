import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

class ProdutoJdbc {
    private int id;
    private String nome;
    private double preco;

    public ProdutoJdbc(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return String.format("Produto{id=%d, nome='%s', preco=R$ %.2f}", id, nome, preco);
    }
}

public class EX16 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testes_db";
        String usuario = "root";
        String senha = "";

        String sql = "SELECT id, nome, preco FROM produtos WHERE id = ?";
        int idBuscado = 1;

        try (Connection conn = DriverManager.getConnection(url, usuario, senha);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idBuscado);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    ProdutoJdbc produto = new ProdutoJdbc(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getDouble("preco")
                    );
                    System.out.println("Produto encontrado: " + produto);
                } else {
                    System.out.println("Nenhum produto encontrado com o ID " + idBuscado);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar produto: " + e.getMessage());
        }
    }
}