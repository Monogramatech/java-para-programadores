public class Abstrata {
    public static void main(String[] args) {
        // tela:Abstrata
        Pagavel[] itens = { new Livro(40), new Caneta(5) };
        for (Pagavel item : itens) {
            System.out.println(item.calcularTotal());
        }
        // tela:fim
    }
}

interface Pagavel {
    double calcularTotal();
}

// tela:AbstrataProduto
abstract class Produto implements Pagavel {
    private double preco;
    public Produto(double preco) { this.preco = preco; }
    @Override
    public double calcularTotal() { return preco; }
}
// tela:fim

// tela:AbstrataFilhas
class Livro extends Produto {
    public Livro(double preco) { super(preco); }
}

class Caneta extends Produto {
    public Caneta(double preco) { super(preco); }
}
// tela:fim
