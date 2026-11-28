import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;

public class EX02 {
    public static void main(String[] args) throws IOException {
        Path arquivo = Path.of("info.txt");
        if (Files.notExists(arquivo)) {
            Files.writeString(arquivo, "Arquivo de teste para metadados.");
        }

        Path caminhoAbsoluto = arquivo.toAbsolutePath();
        long tamanhoBytes = Files.size(arquivo);
        FileTime ultimaModificacao = Files.getLastModifiedTime(arquivo);

        System.out.println("Caminho absoluto: " + caminhoAbsoluto);
        System.out.println("Tamanho: " + tamanhoBytes + " bytes");
        System.out.println("Última modificação: " + ultimaModificacao);
    }
}