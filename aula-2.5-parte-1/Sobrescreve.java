public class Sobrescreve {
    public static void main(String[] args) {
        // tela:Sobrescreve
        Pagavel[] itens = { new Livro(), new Frete() };
        for (Pagavel item : itens) {
            System.out.println(item.resumo());
        }
        // tela:fim
    }
}

interface Pagavel {
    double calcularTotal();

    default String resumo() {
        return "Total: " + calcularTotal();
    }
}

class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}

// tela:SobrescreveFrete
class Frete implements Pagavel {
    @Override
    public double calcularTotal() { return 15; }
    @Override
    public String resumo() { return "Frete: " + calcularTotal(); }
}
// tela:fim
