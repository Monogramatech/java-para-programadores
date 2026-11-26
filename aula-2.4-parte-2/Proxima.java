public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Pagavel p = new Livro();
        System.out.println(p.resumo());
        // tela:fim
    }
}

// tela:ProximaTipos
interface Pagavel {
    double calcularTotal();
    default String resumo() { return "Total: " + calcularTotal(); }
}

class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}
// tela:fim
