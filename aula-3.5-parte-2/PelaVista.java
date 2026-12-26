import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PelaVista {
    public static void main(String[] args) {
        // tela:PelaVista
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno"));
        List<String> soLeitura = Collections.unmodifiableList(nomes);
        soLeitura.remove("Ana");
        // tela:fim
    }
}
