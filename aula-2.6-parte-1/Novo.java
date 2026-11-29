public class Novo {
    public static void main(String[] args) {
        // tela:Novo
        Ponto p = new Ponto(1, 2);
        Ponto q = new Ponto(p.x() + 1, p.y());
        System.out.println(p);
        System.out.println(q);
        // tela:fim
    }
}

record Ponto(int x, int y) {}
