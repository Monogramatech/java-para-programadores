public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Pagavel[] itens = { new Livro(), new Frete(), new Assinatura() };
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

class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}

class Frete implements Pagavel {
    @Override
    public double calcularTotal() { return 15; }
}

// tela:ExercicioAssinatura
class Assinatura implements Pagavel {
    @Override
    public double calcularTotal() { return 25; }
}
// tela:fim
