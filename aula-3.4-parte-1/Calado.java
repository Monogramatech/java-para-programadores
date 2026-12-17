import java.util.ArrayList;
import java.util.List;

public class Calado {
    public static void main(String[] args) {
        // tela:Calado
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno", "Bia"));
        for (String n : nomes) {
            if (n.startsWith("B")) {
                nomes.remove(n);
            }
        }
        System.out.println(nomes);
        // tela:fim
    }
}
