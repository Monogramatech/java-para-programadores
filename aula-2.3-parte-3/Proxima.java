public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Pagavel p = new Livro();
        System.out.println(p.calcularTotal());
        // tela:fim
    }
}

// tela:ProximaTipos
interface Pagavel {
    double calcularTotal();
}

class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}
// tela:fim
