import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Longo {
    public static void main(String[] args) {
        Map<String, List<String>> turmas = new HashMap<>();
        String turma = "A";
        String nome = "Ana";
        // tela:Longo
        List<String> lista = turmas.get(turma);
        if (lista == null) {
            lista = new ArrayList<>();
            turmas.put(turma, lista);
        }
        lista.add(nome);
        // tela:fim
        System.out.println(turmas);
    }
}
