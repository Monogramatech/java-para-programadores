import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        List<String> palavras = List.of("java", "map", "java", "set", "java");
        Map<String, Integer> contagem = new HashMap<>();
        for (String p : palavras) {
            contagem.put(p, contagem.getOrDefault(p, 0) + 1);
        }
        System.out.println(contagem);
        // tela:fim
    }
}
