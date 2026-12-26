import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Declara {
    public static void main(String[] args) {
        {
            // tela:DeclaraArray
            List<String> nomes = new ArrayList<>();
            nomes.add("Ana");
            System.out.println(nomes.getFirst());
            // tela:fim
        }
        {
            // tela:DeclaraLinked
            List<String> nomes = new LinkedList<>();
            nomes.add("Ana");
            System.out.println(nomes.getFirst());
            // tela:fim
        }
    }
}
