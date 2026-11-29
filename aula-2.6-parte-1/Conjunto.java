import java.util.HashSet;

public class Conjunto {
    public static void main(String[] args) {
        // tela:Conjunto
        var pontos = new HashSet<Ponto>();
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(1, 2));
        System.out.println(pontos.size());
        // tela:fim
    }
}

record Ponto(int x, int y) {}
