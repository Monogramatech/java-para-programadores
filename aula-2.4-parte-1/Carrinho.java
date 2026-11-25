public class Carrinho {
    public static void main(String[] args) {
        // tela:Carrinho
        Pagavel[] itens = { new Livro(), new Frete() };
        double total = 0;
        for (Pagavel item : itens) {
            total += item.calcularTotal();
        }
        System.out.println("Total: " + total);
        // tela:fim
    }
}

interface Pagavel {
    double calcularTotal();
}

// tela:CarrinhoTipos
class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}

class Frete implements Pagavel {
    @Override
    public double calcularTotal() { return 15; }
}
// tela:fim
