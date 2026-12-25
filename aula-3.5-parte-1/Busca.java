import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Busca {
    public static void main(String[] args) {
        // tela:Busca
        List<Integer> numeros = new ArrayList<>(List.of(7, 9, 4, 10, 6));
        Collections.sort(numeros);
        System.out.println(numeros);
        System.out.println(Collections.binarySearch(numeros, 9));
        // tela:fim
    }
}
