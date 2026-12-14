import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        List<Integer> comRepetidos = List.of(3, 1, 3, 2, 1);
        Set<Integer> semRepetidos = new LinkedHashSet<>(comRepetidos);
        System.out.println(semRepetidos);
        // tela:fim
    }
}
