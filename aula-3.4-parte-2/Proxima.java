import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Proxima {
    record Pessoa(String nome, int idade) implements Comparable<Pessoa> {
        @Override
        public int compareTo(Pessoa outra) {
            return Integer.compare(idade, outra.idade);
        }
    }

    public static void main(String[] args) {
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        pessoas.add(new Pessoa("Carla", 21));
        Collections.sort(pessoas);
        // tela:Proxima
        pessoas.sort(Comparator.comparing(p -> p.nome()));
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
        // tela:fim
    }
}
