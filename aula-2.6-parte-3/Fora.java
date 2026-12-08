public class Fora {
    public static void main(String[] args) {
        System.out.println(new Losango(2, 3));
    }
}

sealed interface Forma permits Circulo, Quadrado {}
record Circulo(double raio) implements Forma {}
record Quadrado(double lado) implements Forma {}
// tela:Fora
record Losango(double d1, double d2) implements Forma {}
// tela:fim
