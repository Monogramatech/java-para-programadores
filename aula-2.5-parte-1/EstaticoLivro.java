public class EstaticoLivro {
    public static void main(String[] args) {
        // tela:EstaticoLivro
        Pagavel[] itens = { new Livro(), new Frete() };
        System.out.println(Livro.somar(itens));
        // tela:fim
    }
}

interface Pagavel {
    double calcularTotal();

    static double somar(Pagavel[] itens) {
        double total = 0;
        for (Pagavel item : itens) {
            total += item.calcularTotal();
        }
        return total;
    }
}

class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}

class Frete implements Pagavel {
    @Override
    public double calcularTotal() { return 15; }
}
