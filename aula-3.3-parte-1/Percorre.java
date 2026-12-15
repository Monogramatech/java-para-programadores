import java.util.HashMap;
import java.util.Map;

public class Percorre {
    public static void main(String[] args) {
        // tela:Percorre
        Map<String, Integer> idades = new HashMap<>();
        idades.put("Ana", 30);
        idades.put("Bruno", 25);
        idades.put("Carla", 41);
        for (Map.Entry<String, Integer> e : idades.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
        }
        System.out.println(idades.keySet());
        System.out.println(idades.values());
        // tela:fim
    }
}
