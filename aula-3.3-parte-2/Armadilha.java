import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Armadilha {
    public static void main(String[] args) {
        // tela:Armadilha
        Map<String, List<String>> turmas = new HashMap<>();
        turmas.getOrDefault("A", new ArrayList<>()).add("Ana");
        System.out.println(turmas);
        // tela:fim
    }
}
