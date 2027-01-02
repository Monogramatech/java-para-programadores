import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;

public class Proxima {
    public static void main(String[] args) throws IOException {
        byte[] dados = new byte[20_000];
        new Random(1).nextBytes(dados);
        Files.write(Path.of("foto.jpg"), dados);
        Files.writeString(Path.of("compras.txt"), "pão\nleite\ncafé\n");
        Path foto = Path.of("foto.jpg");
        Path copia = Path.of("copia.jpg");
        Path lista = Path.of("compras.txt");
        // tela:Proxima
        Files.copy(foto, copia);
        List<String> linhas =
                Files.readAllLines(lista);
        // tela:fim
        System.out.println(linhas);
        if (Files.mismatch(Path.of("foto.jpg"), Path.of("copia.jpg")) != -1) {
            throw new IllegalStateException("cópia diferente");
        }
        Files.delete(Path.of("foto.jpg"));
        Files.delete(Path.of("copia.jpg"));
        Files.delete(lista);
    }
}
