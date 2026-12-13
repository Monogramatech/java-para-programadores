import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Medida {
    static long insereNoComeco(List<Integer> lista, int n) {
        long inicio = System.nanoTime();
        for (int i = 0; i < n; i++) {
            lista.add(0, i);
        }
        return (System.nanoTime() - inicio) / 1_000_000;
    }

    public static void main(String[] args) {
        int n = 100_000;
        System.out.println("ArrayList:  " + insereNoComeco(new ArrayList<>(), n) + " ms");
        System.out.println("LinkedList: " + insereNoComeco(new LinkedList<>(), n) + " ms");
    }
}
