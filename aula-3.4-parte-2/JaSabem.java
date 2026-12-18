import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JaSabem {
    public static void main(String[] args) {
        // tela:JaSabem
        List<String> nomes = new ArrayList<>(List.of("Carla", "Ana", "Bruno"));
        Collections.sort(nomes);
        System.out.println(nomes);

        List<Integer> idades = new ArrayList<>(List.of(35, 28, 21));
        Collections.sort(idades);
        System.out.println(idades);
        // tela:fim
        // tela:Compara
        System.out.println("Ana".compareTo("Bruno"));
        System.out.println("Bruno".compareTo("Ana"));
        System.out.println("Ana".compareTo("Ana"));
        // tela:fim
    }
}
