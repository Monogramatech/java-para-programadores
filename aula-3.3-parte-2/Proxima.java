import java.util.ArrayList;
import java.util.List;

public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno", "Carla"));
        for (String n : nomes) {
            if (n.equals("Ana")) {
                nomes.remove(n);
            }
        }
        // tela:fim
        System.out.println(nomes);
    }
}
