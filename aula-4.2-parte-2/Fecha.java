import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Fecha {
    public static void main(String[] args) throws IOException {
        Path arquivo = Path.of("lista.txt");
        // tela:Fecha
        BufferedWriter lista =
                Files.newBufferedWriter(arquivo);
        lista.write("leite");
        lista.close();
        long bytes = Files.size(arquivo);
        System.out.println(bytes + " bytes");
        // tela:fim
    }
}
