import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Repassa {
    // tela:RepassaLe
    static String le(String nome)
            throws IOException {
        return Files.readString(Path.of(nome));
    }
    // tela:fim

    // tela:Repassa
    public static void main(String[] args)
            throws IOException {
        System.out.println(le("notas.txt"));
    }
    // tela:fim
}
