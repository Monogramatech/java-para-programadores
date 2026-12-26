import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Vista {
    public static void main(String[] args) {
        // tela:Vista
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno"));
        List<String> soLeitura = Collections.unmodifiableList(nomes);
        List<String> copia = List.copyOf(nomes);
        nomes.add("Carla");
        System.out.println(soLeitura);
        System.out.println(copia);
        // tela:fim
    }
}
