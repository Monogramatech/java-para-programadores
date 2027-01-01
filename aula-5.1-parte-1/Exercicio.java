import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Exercicio {
    public static void main(String[] args) throws IOException {
        // tela:Exercicio
        try (Writer saida = new FileWriter(
                "acao.txt",
                StandardCharsets.UTF_8)) {
            saida.write("ação");
        }
        // tela:fim
        Files.delete(Path.of("acao.txt"));
    }
}
