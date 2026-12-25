import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inverte {
    public static void main(String[] args) {
        // tela:Inverte
        List<String> nomes = new ArrayList<>(List.of("Carla", "Ana", "Bruno"));
        Collections.reverse(nomes);
        System.out.println(nomes);

        Collections.sort(nomes);
        Collections.reverse(nomes);
        System.out.println(nomes);
        // tela:fim
    }
}
