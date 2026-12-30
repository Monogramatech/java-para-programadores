public class Excecao {
    public static void main(String[] args) {
        // tela:Excecao
        try (Gaveta a = new Gaveta("A")) {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("catch");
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
