import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Curta {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("compras.txt"), "pão\nleite\ncafé\n");
        try (BufferedReader leitor =
                new BufferedReader(new FileReader(
                    "compras.txt",
                    StandardCharsets.UTF_8))) {
            // tela:Curta
            String linha;
            while ((linha = leitor.readLine()) != null) {
                System.out.println(linha);
            }
            // tela:fim
        }
        Files.delete(Path.of("compras.txt"));
    }
}
