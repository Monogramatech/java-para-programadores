public class UmaGaveta {
    public static void main(String[] args) {
        // tela:UmaGaveta
        try (Gaveta a = new Gaveta("A")) {
            System.out.println("usa A");
        }
        // tela:fim
    }
}

// tela:Gaveta
record Gaveta(String nome)
        implements AutoCloseable {
    @Override
    public void close() {
        System.out.println("fecha " + nome);
    }
}
// tela:fim
