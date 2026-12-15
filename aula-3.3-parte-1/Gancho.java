import java.util.HashMap;
import java.util.Map;

public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Map<String, Integer> idades = new HashMap<>();
        idades.put("Ana", 30);
        idades.put("Bruno", 25);
        System.out.println(idades.get("Carla"));
        int idade = idades.get("Carla");
        // tela:fim
        System.out.println(idade);
    }
}
