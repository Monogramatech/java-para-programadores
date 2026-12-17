import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Proxima {
    // tela:Proxima
    record Pessoa(String nome, int idade) {}

    public static void main(String[] args) {
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        Collections.sort(pessoas);
    }
    // tela:fim
}
