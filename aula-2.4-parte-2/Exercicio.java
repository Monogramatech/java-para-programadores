public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Produto tv = new Eletronico(2000);
        System.out.println(tv.descricao() + ": " + tv.calcularTotal());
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

// tela:ExercicioEletronico
class Eletronico extends Produto {
    public Eletronico(double preco) { super(preco); }
    @Override
    public String descricao() { return "Eletrônico"; }
    @Override
    public double calcularTotal() {
        double base = super.calcularTotal();
        return base + base * 0.1;
    }
}
// tela:fim
