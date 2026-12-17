import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class Exercicio {
    public static void main(String[] args) {
        Map<String, Integer> notas = new LinkedHashMap<>();
        notas.put("Ana", 8);
        notas.put("Bruno", 5);
        notas.put("Carla", 9);
        notas.put("Davi", 4);
        // tela:Exercicio
        Iterator<Map.Entry<String, Integer>> it = notas.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < 6) {
                it.remove();
            }
        }
        System.out.println(notas);
        // tela:fim
        // tela:ExercicioLinha
        notas.values().removeIf(nota -> nota < 6);
        // tela:fim
        notas.put("Bruno", 5);
        notas.values().removeIf(nota -> nota < 6);
        System.out.println(notas);
    }
}
