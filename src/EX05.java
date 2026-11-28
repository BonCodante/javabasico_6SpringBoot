import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class EX05 {
    public static void main(String[] args) throws IOException {
        Path diretorioAtual = Path.of(".");

        System.out.println("Itens no diretório atual:");
        try (Stream<Path> itens = Files.list(diretorioAtual)) {
            itens.forEach(caminho -> System.out.println("- " + caminho.getFileName()));
        }
    }
}