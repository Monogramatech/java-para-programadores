import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MaiorMenor {
    // tela:Pessoa
    record Pessoa(String nome, int idade) implements Comparable<Pessoa> {
        @Override
        public int compareTo(Pessoa outra) {
            return Integer.compare(idade, outra.idade);
        }
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:Numeros
        List<Integer> numeros = new ArrayList<>(List.of(7, 9, 4, 10, 6));
        System.out.println(Collections.max(numeros));
        System.out.println(Collections.min(numeros));
        System.out.println(numeros);
        // tela:fim

        // tela:Pessoas
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa("Bruno", 35));
        pessoas.add(new Pessoa("Ana", 28));
        pessoas.add(new Pessoa("Carla", 21));
        System.out.println(Collections.max(pessoas));
        System.out.println(Collections.min(pessoas));
        // tela:fim
    }
}
