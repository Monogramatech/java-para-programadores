import java.util.LinkedList;
import java.util.List;

public class Troca {
    public static void main(String[] args) {
        // tela:Troca
        List<String> nomes = new LinkedList<>(List.of("Ana", "Bruno"));
        nomes.add(1, "Carla");
        System.out.println(nomes);
        // tela:fim
    }
}
