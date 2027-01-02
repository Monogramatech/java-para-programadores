import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Pedacos {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("letras.txt"), "ABCDEFGHIJ");
        try (InputStream entrada =
                new FileInputStream("letras.txt");
             OutputStream saida =
                new FileOutputStream("copia.txt")) {
            // tela:Pedacos
            byte[] buffer = new byte[4];
            int lidos = entrada.read(buffer);
            while (lidos != -1) {
                System.out.print(lidos + " ");
                saida.write(buffer, 0, lidos);
                lidos = entrada.read(buffer);
            }
            // tela:fim
        }
        if (Files.mismatch(Path.of("letras.txt"), Path.of("copia.txt")) != -1) {
            throw new IllegalStateException("cópia diferente");
        }
        Files.delete(Path.of("letras.txt"));
        Files.delete(Path.of("copia.txt"));
    }
}
