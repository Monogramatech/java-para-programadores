public class Outro {
    public static void main(String[] args) {
        // tela:Outro
        int[] notas = {7, 8};
        try {
            System.out.println(notas[2]);
        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("Fim.");
        // tela:fim
    }
}
