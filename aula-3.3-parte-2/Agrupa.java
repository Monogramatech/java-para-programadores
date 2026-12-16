import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Agrupa {
    public static void main(String[] args) {
        // tela:Agrupa
        String[] nomes = {"Ana", "Bruno", "Carla", "Davi"};
        String[] turma = {"A", "B", "A", "B"};
        Map<String, List<String>> turmas = new HashMap<>();
        for (int i = 0; i < nomes.length; i++) {
            turmas.computeIfAbsent(turma[i], t -> new ArrayList<>())
                  .add(nomes[i]);
        }
        System.out.println(turmas);
        // tela:fim
    }
}
