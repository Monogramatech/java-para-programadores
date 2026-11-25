public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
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

// tela:ProximaTipos
class Livro implements Pagavel {
    private double preco;
    public Livro(double preco) { this.preco = preco; }
    @Override public double calcularTotal() { return preco; }
}

class Caneta implements Pagavel {
    private double preco;
    public Caneta(double preco) { this.preco = preco; }
    @Override public double calcularTotal() { return preco; }
}
// tela:fim
