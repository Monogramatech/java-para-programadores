import java.util.ArrayList;
import java.util.List;

public class Lambda {
    record Pessoa(String nome, int idade) {}

    public static void main(String[] args) {
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        pessoas.add(new Pessoa("Carla", 21));
        // tela:Lambda
        pessoas.sort((a, b) -> a.nome().compareTo(b.nome()));
        for (Pessoa p : pessoas) {
            System.out.println(p);
        }
        // tela:fim
    }
}
