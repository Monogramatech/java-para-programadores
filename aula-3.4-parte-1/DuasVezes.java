import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DuasVezes {
    public static void main(String[] args) {
        // tela:DuasVezes
        List<String> nomes = new ArrayList<>(List.of("Ana", "Bruno", "Bia"));
        Iterator<String> it = nomes.iterator();
        it.next();
        it.remove();
        it.remove();
        // tela:fim
    }
}
