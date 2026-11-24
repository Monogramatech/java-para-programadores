import java.util.HashSet;
import java.util.Objects;

public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        var pontos = new HashSet<Ponto>();
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(1, 2));
        System.out.println(pontos.size());
        // tela:fim
    }
}

// tela:ExercicioDado
class Ponto {
    private int x;
    private int y;

    public Ponto(int x, int y) { this.x = x; this.y = y; }
// tela:fim

    // tela:ExercicioEquals
    @Override
    public boolean equals(Object o) {
        if (o instanceof Ponto p) {
            return x == p.x && y == p.y;
        }
        return false;
    }
    // tela:fim

    // tela:ExercicioHash
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
    // tela:fim
}
