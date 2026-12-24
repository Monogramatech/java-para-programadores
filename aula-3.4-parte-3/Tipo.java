import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Tipo {
    record Pessoa(String nome, int idade) {}

    public static void main(String[] args) {
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Carla", 21));
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        // tela:Tipo
        pessoas.sort(Comparator.comparing((Pessoa p) -> p.idade()).reversed());
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
        // tela:fim
        pessoas.sort(Comparator.comparing((Pessoa p) -> p.nome()));   // embaralha de novo: Ana, Bruno, Carla
        // tela:Variavel
        Comparator<Pessoa> porIdade = Comparator.comparing(p -> p.idade());
        pessoas.sort(porIdade.reversed());
        // tela:fim
        System.out.println(pessoas);
    }
}
