import java.nio.file.Files;
import java.nio.file.Path;

public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        String texto = Files.readString(Path.of("notas.txt"));
        System.out.println(texto);
        // tela:fim
    }
}
