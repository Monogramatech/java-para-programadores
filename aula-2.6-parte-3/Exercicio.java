public class Exercicio {
    // tela:Exercicio
    static double area(Forma f) {
        return switch (f) {
            case Circulo(double r) -> Math.PI * r * r;
            case Quadrado(double l) -> l * l;
            case Triangulo(double b, double h) -> b * h / 2;
        };
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:ExercicioUso
        System.out.println(area(new Triangulo(4, 3)));
        // tela:fim
    }
}

sealed interface Forma permits Circulo, Quadrado, Triangulo {}
record Circulo(double raio) implements Forma {}
record Quadrado(double lado) implements Forma {}
record Triangulo(double base, double altura) implements Forma {}
