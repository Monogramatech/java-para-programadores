import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Desempate {
    // tela:Desempate
    record Pessoa(String nome, int idade) implements Comparable<Pessoa> {
        @Override
        public int compareTo(Pessoa outra) {
            int c = Integer.compare(idade, outra.idade);
            if (c != 0) {
                return c;
            }
            return nome.compareTo(outra.nome);
        }
    }
    // tela:fim

    public static void main(String[] args) {
        Set<Pessoa> conjunto = new TreeSet<>(List.of(
                new Pessoa("Davi", 28), new Pessoa("Bruno", 35), new Pessoa("Ana", 28)));
        System.out.println(conjunto.size());
        for (Pessoa p : conjunto) {
            System.out.println(p);
        }
    }
}
