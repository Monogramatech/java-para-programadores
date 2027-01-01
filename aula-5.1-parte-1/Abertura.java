import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Abertura {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("ola.txt"), "olá");
        // tela:Abertura
        try (Reader leitor = new FileReader(
                "ola.txt",
                StandardCharsets.ISO_8859_1)) {
            String texto = leitor.readAllAsString();
            System.out.println(texto);
        }
        // tela:fim
        Files.delete(Path.of("ola.txt"));
    }
}
