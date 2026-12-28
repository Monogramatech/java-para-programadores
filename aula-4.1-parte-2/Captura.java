import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Captura {
    public static void main(String[] args) {
        // tela:Captura
        try {
            String texto = Files.readString(Path.of("notas.txt"));
            System.out.println(texto);
        } catch (IOException e) {
            System.out.println("Não consegui ler: " + e.getMessage());
        }
        // tela:fim
    }
}
