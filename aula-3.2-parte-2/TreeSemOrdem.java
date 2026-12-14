import java.util.Set;
import java.util.TreeSet;

public class TreeSemOrdem {
    public static void main(String[] args) {
        // tela:TreeSemOrdem
        Set<Ponto> pontos = new TreeSet<>();
        pontos.add(new Ponto(1, 2));
        // tela:fim
    }
}

record Ponto(int x, int y) {}
