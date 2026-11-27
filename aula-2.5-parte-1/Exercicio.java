public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Pagavel p = new Livro();
        System.out.println(p.comDesconto(10));
        // tela:fim
    }
}

// tela:ExercicioPagavel
interface Pagavel {
    double calcularTotal();

    default double comDesconto(double percentual) {
        return calcularTotal() * (1 - percentual / 100);
    }
}
// tela:fim

class Livro implements Pagavel {
    @Override
    public double calcularTotal() { return 40; }
}
