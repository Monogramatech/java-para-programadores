public class Falta {
    // tela:Falta
    static double area(Forma f) {
        return switch (f) {
            case Circulo c -> Math.PI * c.raio() * c.raio();
            case Quadrado q -> q.lado() * q.lado();
        };
    }
    // tela:fim

    public static void main(String[] args) {
        System.out.println(area(new Quadrado(3)));
    }
}

// tela:FaltaTipos
sealed interface Forma permits Circulo, Quadrado, Triangulo {}
record Circulo(double raio) implements Forma {}
record Quadrado(double lado) implements Forma {}
record Triangulo(double base, double altura) implements Forma {}
// tela:fim
