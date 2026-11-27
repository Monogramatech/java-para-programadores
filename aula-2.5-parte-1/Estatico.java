public class Estatico {
    public static void main(String[] args) {
        // tela:Estatico
        Pagavel[] itens = { new Livro(), new Frete() };
        System.out.println(Pagavel.somar(itens));
        // tela:fim
    }
}

// tela:EstaticoPagavel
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
// tela:fim

class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}

class Frete implements Pagavel {
    @Override
    public double calcularTotal() { return 15; }
}
