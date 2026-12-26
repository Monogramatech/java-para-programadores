import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Total {
    // tela:Metodo
    static int total(List<Integer> notas) {
        int soma = 0;
        for (int nota : notas) {
            soma += nota;
        }
        return soma;
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:Chamadas
        System.out.println(total(new ArrayList<>(List.of(7, 8))));
        System.out.println(total(new LinkedList<>(List.of(7, 8))));
        System.out.println(total(List.of(7, 8)));
        // tela:fim
    }
}
