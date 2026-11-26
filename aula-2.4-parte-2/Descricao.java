public class Descricao {
    public static void main(String[] args) {
        // tela:Descricao
        Produto[] itens = { new Livro(40), new Caneta(5) };
        for (Produto p : itens) {
            System.out.println(p.descricao() + ": " + p.calcularTotal());
        }
        // tela:fim
    }
}

interface Pagavel {
    double calcularTotal();
}

// tela:DescricaoProduto
abstract class Produto implements Pagavel {
    private double preco;
    public Produto(double preco) { this.preco = preco; }
    @Override
    public double calcularTotal() { return preco; }
    public abstract String descricao();
}
// tela:fim

// tela:DescricaoFilhas
class Livro extends Produto {
    public Livro(double preco) { super(preco); }
    @Override
    public String descricao() { return "Livro"; }
}

class Caneta extends Produto {
    public Caneta(double preco) { super(preco); }
    @Override
    public String descricao() { return "Caneta"; }
}
// tela:fim
