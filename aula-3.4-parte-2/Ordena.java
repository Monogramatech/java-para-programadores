import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ordena {
    // tela:Pessoa
    record Pessoa(String nome, int idade) implements Comparable<Pessoa> {
        @Override
        public int compareTo(Pessoa outra) {
            return Integer.compare(idade, outra.idade);
        }
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:Ordena
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        pessoas.add(new Pessoa("Carla", 21));
        Collections.sort(pessoas);
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
        // tela:fim
    }
}
