import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        List<String> palavras = List.of("set", "map", "stream", "java", "list");
        Map<String, List<String>> porLetra = new TreeMap<>();
        for (String p : palavras) {
            String letra = p.substring(0, 1);
            porLetra.computeIfAbsent(letra, k -> new ArrayList<>())
                    .add(p);
        }
        System.out.println(porLetra);
        // tela:fim
    }
}
