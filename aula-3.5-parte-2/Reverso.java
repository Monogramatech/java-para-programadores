import java.util.ArrayList;
import java.util.List;

// Fora da tela: confere que o reversed() é uma vista (fala 15), e não uma cópia.
public class Reverso {
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>(List.of(5, 3, 1, 4));
        List<Integer> aoContrario = lista.reversed();
        lista.add(9);
        System.out.println(aoContrario);
        aoContrario.add(0);
        System.out.println(lista);
    }
}
