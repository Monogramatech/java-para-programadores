import java.util.ArrayList;
import java.util.List;

public class Gancho {
    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {
        // tela:Gancho
        List nomes = new ArrayList();
        nomes.add("Ana");
        nomes.add(42);
        String segundo = (String) nomes.get(1);
        // tela:fim
    }
}
