import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Proxima {
    public static void main(String[] args) throws IOException {
        Files.write(Path.of("foto.png"), new byte[] {(byte) 0x89, 80, 78, 71, 13, 10, 26, 10});
        // tela:Proxima
        try (InputStream entrada =
                new FileInputStream("foto.png");
             OutputStream saida =
                new FileOutputStream("copia.png")) {
            entrada.transferTo(saida);
        }
        // tela:fim
        if (Files.mismatch(Path.of("foto.png"), Path.of("copia.png")) != -1) {
            throw new IllegalStateException("cópia diferente");
        }
        Files.delete(Path.of("foto.png"));
        Files.delete(Path.of("copia.png"));
    }
}
