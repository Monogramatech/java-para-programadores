public class Padrao {
    public static void main(String[] args) {
        // tela:Padrao
        Pagavel[] itens = { new Livro(), new Frete() };
        for (Pagavel item : itens) {
            System.out.println(item.resumo());
        }
        // tela:fim
    }
}

// tela:PadraoPagavel
interface Pagavel {
    double calcularTotal();

    default String resumo() {
        return "Total: " + calcularTotal();
    }
}
// tela:fim

// tela:PadraoClasses
class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}

class Frete implements Pagavel {
    @Override
    public double calcularTotal() { return 15; }
}
// tela:fim
