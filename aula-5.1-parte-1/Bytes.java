import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Bytes {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("ola.txt"), "olá");
        // tela:Bytes
        try (InputStream entrada =
                new FileInputStream("ola.txt")) {
            int lido = entrada.read();
            while (lido != -1) {
                System.out.print(lido + " ");
                lido = entrada.read();
            }
        }
        // tela:fim
        Files.delete(Path.of("ola.txt"));
    }
}
