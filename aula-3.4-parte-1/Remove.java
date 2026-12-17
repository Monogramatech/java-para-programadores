import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Remove {
    public static void main(String[] args) {
        // tela:Remove
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno", "Bia"));
        Iterator<String> it = nomes.iterator();
        while (it.hasNext()) {
            if (it.next().startsWith("B")) {
                it.remove();
            }
        }
        System.out.println(nomes);
        // tela:fim
    }
}
