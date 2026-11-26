public class Juntos {
    public static void main(String[] args) {
        // tela:Juntos
        Pagavel[] itens = { new Livro(40), new Caneta(5), new Frete() };
        double total = 0;
        for (Pagavel item : itens) {
            total += item.calcularTotal();
        }
        System.out.println("Total: " + total);
        // tela:fim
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

// tela:JuntosFrete
class Frete implements Pagavel {
    @Override
    public double calcularTotal() { return 15; }
}
// tela:fim
