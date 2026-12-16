import java.util.HashMap;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Map<String, Integer> hash = new HashMap<>();
        Map<String, Integer> linked = new LinkedHashMap<>();
        Map<String, Integer> tree = new TreeMap<>();
        for (Map<String, Integer> m : List.of(hash, linked, tree)) {
            m.put("Carla", 41);
            m.put("Ana", 30);
            m.put("Bruno", 25);
            System.out.println(m);
        }
        // tela:fim
    }
}
