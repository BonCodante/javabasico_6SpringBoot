import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class EX04 {
    public static void main(String[] args) throws IOException {
        Path origem = Path.of("relatorio.txt");
        Files.writeString(origem, "Conteúdo importante do relatório.");

        Path pastaBackup = Path.of("backup");
        Files.createDirectories(pastaBackup);

        Path destino = pastaBackup.resolve("relatorio_backup.txt");
        Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Arquivo copiado para: " + destino.toAbsolutePath());
    }
}