public class Imutavel {
    public static void main(String[] args) {
        // tela:Imutavel
        Ponto p = new Ponto(1, 2);
        p.x = 5;
        // tela:fim
        System.out.println(p);
    }
}

record Ponto(int x, int y) {}
