import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Subtracao {
    // tela:Conta
    record Conta(String titular, int saldo) implements Comparable<Conta> {
        @Override
        public int compareTo(Conta outra) {
            return saldo - outra.saldo;
        }
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:Subtracao
        Conta ana = new Conta("Ana", -1_000_000_000);
        Conta bruno = new Conta("Bruno", 2_000_000_000);
        System.out.println(ana.compareTo(bruno));

        List<Conta> contas = new ArrayList<>(List.of(ana, bruno));
        Collections.sort(contas);
        for (Conta c : contas) {
            System.out.println(c);
        }
        // tela:fim
    }
}
