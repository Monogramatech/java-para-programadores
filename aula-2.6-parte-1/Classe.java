import java.util.Objects;

public class Classe {
    public static void main(String[] args) {
        // tela:Classe
        Ponto a = new Ponto(1, 2);
        Ponto b = new Ponto(1, 2);
        System.out.println(a);
        System.out.println(a.equals(b));
        // tela:fim
    }
}

// tela:ClasseCampos
class Ponto {
    private final int x;
    private final int y;

    public Ponto(int x, int y) { this.x = x; this.y = y; }
    public int getX() { return x; }
    public int getY() { return y; }
// tela:fim

    // tela:ClasseMetodos
    @Override
    public boolean equals(Object o) {
        return o instanceof Ponto p && x == p.x && y == p.y;
    }
    @Override
    public int hashCode() { return Objects.hash(x, y); }
    @Override
    public String toString() { return "Ponto[x=" + x + ", y=" + y + "]"; }
}
// tela:fim
