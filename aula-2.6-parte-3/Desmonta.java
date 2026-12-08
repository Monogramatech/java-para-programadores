public class Desmonta {
    // tela:Desmonta
    static double area(Forma f) {
        return switch (f) {
            case Circulo(double r) -> Math.PI * r * r;
            case Retangulo(double l, double a) -> l * a;
        };
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:DesmontaUso
        System.out.println(area(new Retangulo(2, 5)));
        // tela:fim
    }
}

// tela:DesmontaTipos
sealed interface Forma permits Circulo, Retangulo {}
record Circulo(double raio) implements Forma {}
record Retangulo(double largura, double altura) implements Forma {}
// tela:fim
