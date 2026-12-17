import java.util.ArrayList;
import java.util.List;

public class RemoveIf {
    public static void main(String[] args) {
        // tela:RemoveIf
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno", "Bia"));
        nomes.removeIf(n -> n.startsWith("B"));
        System.out.println(nomes);
        // tela:fim
    }
}
