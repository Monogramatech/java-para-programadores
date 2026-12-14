import java.util.HashMap;
import java.util.Map;

public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Map<String, Integer> idades = new HashMap<>();
        idades.put("Ana", 30);
        idades.put("Bruno", 25);
        System.out.println(idades.get("Ana"));
        // tela:fim
    }
}
