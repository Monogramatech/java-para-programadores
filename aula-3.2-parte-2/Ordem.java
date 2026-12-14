import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;

public class Ordem {
    public static void main(String[] args) {
        // tela:Ordem
        List<String> nomes = List.of("Carla", "Ana", "Bruno", "Ana");
        System.out.println(new HashSet<>(nomes));
        System.out.println(new LinkedHashSet<>(nomes));
        System.out.println(new TreeSet<>(nomes));
        // tela:fim
    }
}
