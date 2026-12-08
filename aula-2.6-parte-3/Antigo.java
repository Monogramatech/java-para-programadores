public class Antigo {
    static double area(Forma f) {
        // tela:Antigo
        if (f instanceof Circulo) {
            Circulo c = (Circulo) f;
            return Math.PI * c.raio() * c.raio();
        }
        // tela:fim
        return ((Quadrado) f).lado() * ((Quadrado) f).lado();
    }

    public static void main(String[] args) {
        System.out.println(area(new Circulo(1)));
    }
}

sealed interface Forma permits Circulo, Quadrado {}
record Circulo(double raio) implements Forma {}
record Quadrado(double lado) implements Forma {}
