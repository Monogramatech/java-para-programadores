public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Ponto a = new Ponto(1, 2);
        Ponto b = new Ponto(1, 2);
        System.out.println(a);
        System.out.println(a.equals(b));
        // tela:fim
    }
}

// tela:ProximaTipo
record Ponto(int x, int y) {}
// tela:fim
