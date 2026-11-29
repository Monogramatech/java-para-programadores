public class Getter {
    public static void main(String[] args) {
        // tela:Getter
        Ponto p = new Ponto(1, 2);
        System.out.println(p.getX());
        // tela:fim
    }
}

record Ponto(int x, int y) {}
