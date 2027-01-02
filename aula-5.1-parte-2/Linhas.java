import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Linhas {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("compras.txt"), "pão\nleite\ncafé\n");
        // tela:Linhas
        try (BufferedReader leitor =
                new BufferedReader(new FileReader(
                    "compras.txt",
                    StandardCharsets.UTF_8))) {
            String linha = leitor.readLine();
            while (linha != null) {
                System.out.println(linha);
                linha = leitor.readLine();
            }
        }
        // tela:fim
        Files.delete(Path.of("compras.txt"));
    }
}
