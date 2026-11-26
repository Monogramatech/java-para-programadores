public class SemDescricao {
    public static void main(String[] args) {
        Produto p = new Caneta(5);
        System.out.println(p.descricao());
    }
}

interface Pagavel {
    double calcularTotal();
}

abstract class Produto implements Pagavel {
    private double preco;
    public Produto(double preco) { this.preco = preco; }
    @Override
    public double calcularTotal() { return preco; }
    public abstract String descricao();
}

// tela:SemDescricao
class Caneta extends Produto {
    public Caneta(double preco) { super(preco); }
}
// tela:fim
