import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class EX11 {
    public static void main(String[] args) throws IOException {
        Path arquivo = Path.of("linhas.txt");
        Files.writeString(arquivo, "Linha 1\n\nLinha 2\n   \nLinha 3");

        List<String> todasLinhas = Files.readAllLines(arquivo);
        long linhasNaoVazias = todasLinhas.stream()
                .filter(linha -> !linha.isBlank())
                .count();

        System.out.println("Total de linhas: " + todasLinhas.size());
        System.out.println("Linhas não vazias: " + linhasNaoVazias);
    }
}