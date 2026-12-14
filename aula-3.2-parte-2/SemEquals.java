import java.util.HashSet;
import java.util.Set;

public class SemEquals {
    public static void main(String[] args) {
        // tela:SemEquals
        Set<Ponto> pontos = new HashSet<>();
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(1, 2));
        System.out.println(pontos.size());
        // tela:fim
    }
}

// tela:SemEqualsTipo
class Ponto {
    final int x, y;
    Ponto(int x, int y) { this.x = x; this.y = y; }
}
// tela:fim
