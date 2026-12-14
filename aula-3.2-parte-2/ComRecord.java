import java.util.HashSet;
import java.util.Set;

public class ComRecord {
    public static void main(String[] args) {
        // tela:ComRecord
        Set<Ponto> pontos = new HashSet<>();
        pontos.add(new Ponto(1, 2));
        pontos.add(new Ponto(1, 2));
        System.out.println(pontos.size());
        // tela:fim
    }
}

// tela:ComRecordTipo
record Ponto(int x, int y) {}
// tela:fim
