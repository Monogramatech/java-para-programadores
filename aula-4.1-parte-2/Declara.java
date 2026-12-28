import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Declara {
    // tela:Declara
    static String le(String nome)
            throws IOException {
        return Files.readString(Path.of(nome));
    }
    // tela:fim

    // tela:DeclaraChama
    public static void main(String[] args) {
        System.out.println(le("notas.txt"));
    }
    // tela:fim
}
