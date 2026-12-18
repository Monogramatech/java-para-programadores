import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Exercicio {
    // tela:Produto
    record Produto(String nome, double preco) implements Comparable<Produto> {
        @Override
        public int compareTo(Produto outro) {
            return Double.compare(preco, outro.preco);
        }
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:Exercicio
        List<Produto> produtos = new ArrayList<>();
        produtos.add(new Produto("Caderno", 12.5));
        produtos.add(new Produto("Mochila", 89.9));
        produtos.add(new Produto("Caneta", 3.9));
        Collections.sort(produtos);
        for (Produto p : produtos) {
            System.out.println(p);
        }
        // tela:fim
    }
}
