import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class EX03
{
    public static void main(String[] args) throws IOException {
        Path diretorio = Path.of("dados", "alunos");
        Files.createDirectories(diretorio);

        System.out.println("Diretório criado em: " + diretorio.toAbsolutePath());
    }
}