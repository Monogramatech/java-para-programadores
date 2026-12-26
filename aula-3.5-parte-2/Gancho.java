import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno"));
        List<String> soLeitura = Collections.unmodifiableList(nomes);
        nomes.add("Carla");
        System.out.println(soLeitura);
        // tela:fim
    }
}
