import java.util.ArrayList;
import java.util.List;

public class Pontas {
    public static void main(String[] args) {
        // tela:Antes
        List<Integer> lista = new ArrayList<>(List.of(5, 3, 1, 4));
        System.out.println(lista.get(0));
        System.out.println(lista.get(lista.size() - 1));
        // tela:fim

        // tela:Pontas
        System.out.println(lista.getFirst());
        System.out.println(lista.getLast());
        System.out.println(lista.reversed());
        System.out.println(lista);
        // tela:fim
    }
}
