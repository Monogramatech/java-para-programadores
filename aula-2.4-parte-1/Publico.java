public class Publico {
    public static void main(String[] args) {
        Pagavel p = new Frete();
        System.out.println(p.calcularTotal());
    }
}

interface Pagavel {
    double calcularTotal();
}

// tela:Publico
class Frete implements Pagavel {
    @Override
    double calcularTotal() { return 15; }
}
// tela:fim
