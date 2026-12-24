import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Desempate {
    record Pessoa(String nome, int idade) {}

    public static void main(String[] args) {
        // tela:Desempate
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Davi", 28));
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        pessoas.add(new Pessoa("Carla", 21));
        pessoas.sort(Comparator.comparing((Pessoa p) -> p.idade())
                               .thenComparing(p -> p.nome()));
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
        // tela:fim
    }
}
