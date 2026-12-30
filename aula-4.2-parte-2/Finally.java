import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Finally {
    public static void main(String[] args) throws IOException {
        Path arquivo = Path.of("compras.txt");
        // tela:Finally
        BufferedReader leitor =
                Files.newBufferedReader(arquivo);
        try {
            System.out.println(leitor.readLine());
        } finally {
            leitor.close();
        }
        // tela:fim
    }
}
