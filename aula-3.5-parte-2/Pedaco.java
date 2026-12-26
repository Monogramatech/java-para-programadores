import java.util.ArrayList;
import java.util.List;

public class Pedaco {
    public static void main(String[] args) {
        // tela:Pedaco
        List<Integer> lista = new ArrayList<>(List.of(5, 3, 1, 4));
        List<Integer> pedaco = lista.subList(0, 2);
        lista.set(0, 9);
        System.out.println(pedaco);
        // tela:fim
    }
}
