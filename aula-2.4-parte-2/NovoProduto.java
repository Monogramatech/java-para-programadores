public class NovoProduto {
    public static void main(String[] args) {
        // tela:NovoProduto
        Produto p = new Produto(10);
        // tela:fim
        System.out.println(p.calcularTotal());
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
}
