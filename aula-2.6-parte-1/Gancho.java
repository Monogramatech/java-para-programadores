public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Ponto a = new Ponto(1, 2);
        Ponto b = new Ponto(1, 2);
        System.out.println(a);
        System.out.println(a.equals(b));
        // tela:fim
    }
}

// tela:GanchoTipo
record Ponto(int x, int y) {}
// tela:fim
