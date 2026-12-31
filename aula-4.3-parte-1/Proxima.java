import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Proxima {
    public static void main(String[] args) throws IOException {
        Path arquivo = Path.of("ola.txt");
        // tela:Proxima
        String texto = "olá";
        Files.writeString(arquivo, texto);
        System.out.println(texto.length());
        System.out.println(Files.size(arquivo));
        // tela:fim
        Files.delete(arquivo);
    }
}
