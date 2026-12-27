public class Retorno {
    // tela:Retorno
    static int divide(int a, int b) {
        try {
            return a / b;
        } finally {
            System.out.println("O finally rodou.");
        }
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:RetornoChama
        System.out.println(divide(10, 2));
        // tela:fim
    }
}
