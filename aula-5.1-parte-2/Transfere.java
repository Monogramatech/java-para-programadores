import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

public class Transfere {
    public static void main(String[] args) throws IOException {
        byte[] dados = new byte[20_000];
        new Random(1).nextBytes(dados);
        Files.write(Path.of("foto.jpg"), dados);
        // tela:Transfere
        try (InputStream entrada =
                new FileInputStream("foto.jpg");
             OutputStream saida =
                new FileOutputStream("copia.jpg")) {
            entrada.transferTo(saida);
        }
        // tela:fim
        if (Files.mismatch(Path.of("foto.jpg"), Path.of("copia.jpg")) != -1) {
            throw new IllegalStateException("cópia diferente");
        }
        Files.delete(Path.of("foto.jpg"));
        Files.delete(Path.of("copia.jpg"));
    }
}
