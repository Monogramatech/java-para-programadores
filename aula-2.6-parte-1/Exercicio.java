public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Ponto a = new Ponto(0, 0);
        Ponto b = new Ponto(3, 4);
        System.out.println(a.distancia(b));
        // tela:fim
    }
}

// tela:ExercicioPonto
record Ponto(double x, double y) {
    double distancia(Ponto outro) {
        double dx = x - outro.x();
        double dy = y - outro.y();
        return Math.sqrt(dx * dx + dy * dy);
    }
}
// tela:fim
