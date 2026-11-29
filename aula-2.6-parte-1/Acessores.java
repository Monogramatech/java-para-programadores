public class Acessores {
    public static void main(String[] args) {
        // tela:Acessores
        Ponto p = new Ponto(1, 2);
        System.out.println(p.x() + ", " + p.y());
        // tela:fim
    }
}

record Ponto(int x, int y) {}
