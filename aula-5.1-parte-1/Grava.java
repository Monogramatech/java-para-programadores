import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Grava {
    public static void main(String[] args) throws IOException {
        // tela:Grava
        try (Writer saida = new FileWriter(
                "ola.txt",
                StandardCharsets.UTF_8)) {
            saida.write("olá");
        }
        long bytes = Files.size(Path.of("ola.txt"));
        System.out.println(bytes + " bytes");
        // tela:fim
        Files.delete(Path.of("ola.txt"));
    }
}
