import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class EX01 {
    public static void main(String[] args) throws IOException {
        Path arquivo = Path.of("mensagem.txt");

        Files.writeString(arquivo, "Olá, Java 17! Escrevendo e lendo com NIO.2.");
        String conteudo = Files.readString(arquivo);

        System.out.println("Conteúdo lido: " + conteudo);
    }
}