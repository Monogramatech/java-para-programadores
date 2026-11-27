public class Conflito {
    public static void main(String[] args) {
        Frete f = new Frete();
        System.out.println(f.resumo());
    }
}

// tela:ConflitoInterfaces
interface Pagavel {
    double calcularTotal();
    default String resumo() { return "Total: " + calcularTotal(); }
}

interface Rastreavel {
    String codigo();
    default String resumo() { return "Código: " + codigo(); }
}
// tela:fim

// tela:ConflitoFrete
class Frete implements Pagavel, Rastreavel {
    @Override
    public double calcularTotal() { return 15; }
    @Override
    public String codigo() { return "BR123"; }
}
// tela:fim
