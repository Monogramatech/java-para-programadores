import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Sobra {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("letras.txt"), "ABCDEFGHIJ");
        try (InputStream entrada =
                new FileInputStream("letras.txt");
             OutputStream saida =
                new FileOutputStream("copia.txt")) {
            // tela:Sobra
            byte[] buffer = new byte[4];
            int lidos = entrada.read(buffer);
            while (lidos != -1) {
                saida.write(buffer);
                lidos = entrada.read(buffer);
            }
            // tela:fim
        }
        System.out.println(Files.readString(Path.of("copia.txt")));
        Files.delete(Path.of("letras.txt"));
        Files.delete(Path.of("copia.txt"));
    }
}
