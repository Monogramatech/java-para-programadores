import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExLetras {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("acao.txt"), "ação");
        // tela:ExLetras
        try (Reader leitor = new FileReader(
                "acao.txt",
                StandardCharsets.UTF_8)) {
            int lido = leitor.read();
            while (lido != -1) {
                System.out.print(lido + " ");
                lido = leitor.read();
            }
        }
        // tela:fim
        Files.delete(Path.of("acao.txt"));
    }
}
