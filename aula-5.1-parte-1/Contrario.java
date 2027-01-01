import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Contrario {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("ola.txt"), "olá",
                StandardCharsets.ISO_8859_1);
        // tela:Contrario
        try (Reader leitor = new FileReader(
                "ola.txt",
                StandardCharsets.UTF_8)) {
            String texto = leitor.readAllAsString();
            System.out.println(texto);
        }
        // tela:fim
        Files.delete(Path.of("ola.txt"));
    }
}
