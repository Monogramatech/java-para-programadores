import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PorDentro {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno", "Carla"));
        // tela:ForEach
        for (String n : nomes) {
            System.out.println(n);
        }
        // tela:fim
        // tela:PorDentro
        Iterator<String> it = nomes.iterator();
        while (it.hasNext()) {
            String n = it.next();
            System.out.println(n);
        }
        // tela:fim
    }
}
