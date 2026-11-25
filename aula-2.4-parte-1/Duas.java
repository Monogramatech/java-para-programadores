public class Duas {
    public static void main(String[] args) {
        // tela:Duas
        Frete f = new Frete();
        Pagavel p = f;
        Rastreavel r = f;
        System.out.println(p.calcularTotal());
        System.out.println(r.codigo());
        // tela:fim
    }
}

interface Pagavel {
    double calcularTotal();
}

// tela:DuasTipos
interface Rastreavel {
    String codigo();
}

class Frete implements Pagavel, Rastreavel {
    @Override
    public double calcularTotal() { return 15; }
    @Override
    public String codigo() { return "BR123"; }
}
// tela:fim
