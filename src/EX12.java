import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class EX12 {
    public static void main(String[] args) throws IOException {
        Path pastaRaiz = Path.of(".");

        try (Stream<Path> arvore = Files.walk(pastaRaiz)) {
            long totalArquivosJava = arvore
                    .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".java"))
                    .count();

            System.out.println("Total de arquivos .java encontrados: " + totalArquivosJava);
        }
    }
}