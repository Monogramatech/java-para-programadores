import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Pula {
    public static void main(String[] args) throws IOException {
        Path arquivo = Path.of("lista.txt");
        // tela:Pula
        String item = null;
        BufferedWriter lista =
                Files.newBufferedWriter(arquivo);
        lista.write("leite");
        lista.write(item.trim());
        lista.close();
        // tela:fim
    }
}
