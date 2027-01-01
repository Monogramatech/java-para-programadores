import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

public class SemCharset {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("ola.txt"), "olá");
        // tela:SemCharset
        try (Reader leitor =
                new FileReader("ola.txt")) {
            int lido = leitor.read();
            while (lido != -1) {
                System.out.print(lido + " ");
                lido = leitor.read();
            }
        }
        // tela:fim
        Files.delete(Path.of("ola.txt"));
    }
}
