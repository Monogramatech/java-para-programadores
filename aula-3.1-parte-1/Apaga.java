import java.util.ArrayList;
import java.util.List;

public class Apaga {
    public static void main(String[] args) {
        // tela:Apaga
        List<String> nomes = new ArrayList<>();
        List<Integer> numeros = new ArrayList<>();
        System.out.println(nomes.getClass() == numeros.getClass());
        System.out.println(nomes.getClass().getName());
        // tela:fim
    }
}
