import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.stream.Stream;

public class EX13 {
    public static void main(String[] args) throws IOException {
        Path entrada = Path.of("entrada");
        Path processados = Path.of("processados");

        Files.createDirectories(entrada);
        Files.createDirectories(processados);

        // Cria dois arquivos de exemplo na entrada
        Files.writeString(entrada.resolve("pedido1.txt"), "Dados do pedido 1");
        Files.writeString(entrada.resolve("pedido2.txt"), "Dados do pedido 2");

        try (Stream<Path> arquivos = Files.list(entrada)) {
            arquivos.filter(p -> p.toString().endsWith(".txt"))
                    .forEach(arquivo -> {
                        try {
                            Path destino = processados.resolve(arquivo.getFileName());
                            Files.move(arquivo, destino, StandardCopyOption.REPLACE_EXISTING);
                            System.out.println("Movido: " + arquivo.getFileName());
                        } catch (IOException e) {
                            System.err.println("Erro ao mover " + arquivo + ": " + e.getMessage());
                        }
                    });
        }
    }
}