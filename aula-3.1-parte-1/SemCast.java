import java.util.ArrayList;
import java.util.List;

public class SemCast {
    public static void main(String[] args) {
        // tela:SemCast
        List<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        String primeiro = nomes.get(0);
        System.out.println(primeiro.toUpperCase());
        // tela:fim
    }
}
