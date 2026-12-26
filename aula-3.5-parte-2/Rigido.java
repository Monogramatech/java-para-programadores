import java.util.ArrayList;
import java.util.List;

public class Rigido {
    // tela:Rigido
    static int total(ArrayList<Integer> notas) {
        int soma = 0;
        for (int nota : notas) {
            soma += nota;
        }
        return soma;
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:RigidoChama
        List<Integer> notas = List.of(7, 8);
        System.out.println(total(notas));
        // tela:fim
    }
}
