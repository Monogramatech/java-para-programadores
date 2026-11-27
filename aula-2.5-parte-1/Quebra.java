public class Quebra {
    public static void main(String[] args) {
        Pagavel[] itens = { new Livro(), new Frete() };
        for (Pagavel item : itens) {
            System.out.println(item.resumo());
        }
    }
}

// tela:Quebra
interface Pagavel {
    double calcularTotal();
    String resumo();
}
// tela:fim

class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}

class Frete implements Pagavel {
    @Override
    public double calcularTotal() { return 15; }
}
