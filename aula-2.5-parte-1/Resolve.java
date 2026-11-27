public class Resolve {
    public static void main(String[] args) {
        // tela:Resolve
        Frete f = new Frete();
        System.out.println(f.resumo());
        // tela:fim
    }
}

interface Pagavel {
    double calcularTotal();
    default String resumo() { return "Total: " + calcularTotal(); }
}

interface Rastreavel {
    String codigo();
    default String resumo() { return "Código: " + codigo(); }
}

// tela:ResolveFrete
class Frete implements Pagavel, Rastreavel {
    @Override
    public double calcularTotal() { return 15; }
    @Override
    public String codigo() { return "BR123"; }
    @Override
    public String resumo() {
        return Pagavel.super.resumo() + " | " + Rastreavel.super.resumo();
    }
}
// tela:fim
