public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Encerrando operação.");
        }
        // tela:fim
    }
}
