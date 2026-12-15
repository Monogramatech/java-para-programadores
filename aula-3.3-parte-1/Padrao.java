import java.util.HashMap;
import java.util.Map;

public class Padrao {
    public static void main(String[] args) {
        // tela:Padrao
        Map<String, Integer> idades = new HashMap<>();
        idades.put("Ana", 30);
        System.out.println(idades.containsKey("Carla"));
        System.out.println(idades.getOrDefault("Carla", 0));
        int idade = idades.getOrDefault("Carla", 0);
        System.out.println(idade + 1);
        // tela:fim
    }
}
