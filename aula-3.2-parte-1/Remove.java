import java.util.ArrayList;
import java.util.List;

public class Remove {
    public static void main(String[] args) {
        // tela:Remove
        List<Integer> numeros = new ArrayList<>(List.of(10, 20, 1));
        numeros.remove(1);
        System.out.println(numeros);
        numeros.remove(Integer.valueOf(1));
        System.out.println(numeros);
        // tela:fim
    }
}
