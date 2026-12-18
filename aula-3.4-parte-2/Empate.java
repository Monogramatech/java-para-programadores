import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Empate {
    record Pessoa(String nome, int idade) implements Comparable<Pessoa> {
        @Override
        public int compareTo(Pessoa outra) {
            return Integer.compare(idade, outra.idade);
        }
    }

    public static void main(String[] args) {
        // tela:Empate
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Davi", 28));
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        Collections.sort(pessoas);
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
        Set<Pessoa> conjunto = new TreeSet<>(pessoas);
        System.out.println(conjunto.size());
        // tela:fim
        System.out.println(conjunto.iterator().next().nome());
    }
}
