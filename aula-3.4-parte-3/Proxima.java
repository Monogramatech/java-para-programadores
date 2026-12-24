import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        List<Integer> numeros = new ArrayList<>(List.of(7, 9, 4, 10, 6));
        int posicao = Collections.binarySearch(numeros, 9);
        System.out.println(posicao);
        // tela:fim
    }
}
