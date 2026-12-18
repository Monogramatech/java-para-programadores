public class SubtraiPreco {
    // tela:SubtraiPreco
    record Produto(String nome, double preco) implements Comparable<Produto> {
        @Override
        public int compareTo(Produto outro) {
            return preco - outro.preco;
        }
    }
    // tela:fim

    public static void main(String[] args) {
    }
}
