import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Path arquivo = Path.of("compras.txt");
        try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
            System.out.println(leitor.readLine());
        } catch (IOException e) {
            System.out.println("Não consegui ler: " + e.getMessage());
        }
        // tela:fim
    }
}
