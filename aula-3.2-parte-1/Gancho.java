import java.util.ArrayList;
import java.util.List;

public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno"));
        nomes.add(1, "Carla");
        nomes.add("Ana");
        System.out.println(nomes);
        System.out.println(nomes.get(1) + " " + nomes.size());
        // tela:fim
    }
}
