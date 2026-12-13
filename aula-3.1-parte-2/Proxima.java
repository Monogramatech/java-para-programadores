import java.util.ArrayList;
import java.util.List;

public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno"));
        nomes.add(1, "Carla");
        System.out.println(nomes);
        // tela:fim
    }
}
