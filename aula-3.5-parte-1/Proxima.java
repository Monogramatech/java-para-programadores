import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno"));
        List<String> soLeitura = Collections.unmodifiableList(nomes);
        soLeitura.add("Carla");
        // tela:fim
    }
}
