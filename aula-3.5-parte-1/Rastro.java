import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Fora da tela: mostra quais elementos o binarySearch visita na lista do gancho.
public class Rastro {
    record N(int v) implements Comparable<N> {
        @Override
        public int compareTo(N outro) {
            System.out.println("olhou o " + v);
            return Integer.compare(v, outro.v);
        }
    }

    public static void main(String[] args) {
        List<N> numeros = new ArrayList<>();
        for (int v : new int[] {7, 9, 4, 10, 6}) {
            numeros.add(new N(v));
        }
        // tela:Rastro
        System.out.println(Collections.binarySearch(numeros, new N(9)));
        // tela:fim
    }
}
