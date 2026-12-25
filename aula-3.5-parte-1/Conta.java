import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Conta {
    public static void main(String[] args) {
        // tela:Conta
        List<String> votos = new ArrayList<>(List.of("Ana", "Bruno", "Ana", "Carla", "Ana"));
        System.out.println(Collections.frequency(votos, "Ana"));
        System.out.println(Collections.frequency(votos, new String("Ana")));
        System.out.println(Collections.frequency(votos, "Davi"));
        // tela:fim
    }
}
