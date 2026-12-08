public class Proxima {
    // tela:Proxima
    static double area(Forma f) {
        return switch (f) {
            case Circulo c -> Math.PI * c.raio() * c.raio();
            case Quadrado q -> q.lado() * q.lado();
        };
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:ProximaUso
        System.out.println(area(new Quadrado(3)));
        // tela:fim
    }
}

// tela:ProximaTipos
sealed interface Forma permits Circulo, Quadrado {}
record Circulo(double raio) implements Forma {}
record Quadrado(double lado) implements Forma {}
// tela:fim
