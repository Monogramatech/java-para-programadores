import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Gancho {
    record Pessoa(String nome, int idade) {}

    public static void main(String[] args) {
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        pessoas.add(new Pessoa("Carla", 21));
        // tela:Gancho
        pessoas.sort(Comparator.comparing(p -> p.idade()));
        pessoas.sort(Comparator.comparing(p -> p.idade()).reversed());
        // tela:fim
    }
}
