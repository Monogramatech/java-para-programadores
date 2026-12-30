import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Recurso {
    public static void main(String[] args) throws IOException {
        Path arquivo = Path.of("compras.txt");
        // tela:Recurso
        try (BufferedReader leitor =
                Files.newBufferedReader(arquivo)) {
            System.out.println(leitor.readLine());
        }
        // tela:fim
    }
}
