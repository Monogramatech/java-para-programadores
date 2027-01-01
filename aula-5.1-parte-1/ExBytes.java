import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExBytes {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("acao.txt"), "ação");
        // tela:ExBytes
        try (InputStream entrada =
                new FileInputStream("acao.txt")) {
            int lido = entrada.read();
            while (lido != -1) {
                System.out.print(lido + " ");
                lido = entrada.read();
            }
        }
        // tela:fim
        Files.delete(Path.of("acao.txt"));
    }
}
