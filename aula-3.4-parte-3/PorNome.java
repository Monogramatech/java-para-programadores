import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PorNome {
    // tela:Pessoa
    record Pessoa(String nome, int idade) implements Comparable<Pessoa> {
        @Override
        public int compareTo(Pessoa outra) {
            return Integer.compare(idade, outra.idade);
        }
    }
    // tela:fim

    // tela:Classe
    static class OrdemDeNome implements Comparator<Pessoa> {
        @Override
        public int compare(Pessoa a, Pessoa b) {
            return a.nome().compareTo(b.nome());
        }
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:Usa
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        pessoas.add(new Pessoa("Carla", 21));
        pessoas.sort(new OrdemDeNome());
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
        // tela:fim
    }
}
