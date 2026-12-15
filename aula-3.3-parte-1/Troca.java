import java.util.HashMap;
import java.util.Map;

public class Troca {
    public static void main(String[] args) {
        // tela:Troca
        Map<String, Integer> idades = new HashMap<>();
        System.out.println(idades.put("Ana", 30));
        System.out.println(idades.put("Ana", 31));
        System.out.println(idades.size());
        System.out.println(idades.get("Ana"));
        // tela:fim
    }
}
