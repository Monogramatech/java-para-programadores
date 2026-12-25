import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        List<Double> notas = new ArrayList<>(List.of(7.5, 9.0, 6.0, 8.5));
        double maior = Collections.max(notas);
        double menor = Collections.min(notas);
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
        // tela:fim
    }
}
