import java.util.TreeMap;

public class Extremos {
    public static void main(String[] args) {
        // tela:Extremos
        TreeMap<String, Integer> idades = new TreeMap<>();
        idades.put("Carla", 41);
        idades.put("Ana", 30);
        idades.put("Bruno", 25);
        System.out.println(idades.firstKey());
        System.out.println(idades.lastKey());
        // tela:fim
    }
}
