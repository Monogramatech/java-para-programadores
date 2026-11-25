public class Falta {
    public static void main(String[] args) {
        Pagavel p = new Frete();
        System.out.println(p.calcularTotal());
    }
}

interface Pagavel {
    double calcularTotal();
}

// tela:Falta
class Frete implements Pagavel {
}
// tela:fim
