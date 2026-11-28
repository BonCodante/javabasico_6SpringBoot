import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class EX14 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testes_db";
        String usuario = "root";
        String senha = "";

        try (cone conn = DriverManager.getConnection(url, usuario, senha)) {
            DatabaseMetaData metaData = conn.getMetaData();
            System.out.println("Conectado ao SGBD: " + metaData.getDatabaseProductName());
            System.out.println("Versão: " + metaData.getDatabaseProductVersion());
            System.out.println("Catálogo (Banco): " + conn.getCatalog());
        } catch (SQLException e) {
            System.err.println("Erro de conexão JDBC: " + e.getMessage());
        }
    }
}