public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Pagavel p = new Livro();
        System.out.println(p.calcularTotal());
        // tela:fim
    }
}

// tela:GanchoTipos
interface Pagavel {
    double calcularTotal();
}

class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}
// tela:fim
