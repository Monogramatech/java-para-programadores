public class Duas {
    public static void main(String[] args) {
        // tela:Duas
        try (Gaveta a = new Gaveta("A");
             Gaveta b = new Gaveta("B")) {
            System.out.println("usa A e B");
        }
        // tela:fim
    }
}

record Gaveta(String nome)
        implements AutoCloseable {
    @Override
    public void close() {
        System.out.println("fecha " + nome);
    }
}
