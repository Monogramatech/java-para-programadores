public class Sempre {
    // tela:Sempre
    static void divide(int a, int b) {
        try {
            System.out.println("Resultado: " + a / b);
        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Encerrando operação.");
        }
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:SempreChama
        divide(10, 2);
        divide(10, 0);
        // tela:fim
    }
}
