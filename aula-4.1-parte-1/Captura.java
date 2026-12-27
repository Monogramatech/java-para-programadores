public class Captura {
    public static void main(String[] args) {
        // tela:Captura
        try {
            int resultado = 10 / 0;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("Fim.");
        // tela:fim
    }
}
