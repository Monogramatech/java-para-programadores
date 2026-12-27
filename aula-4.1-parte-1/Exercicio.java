public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        String texto = "doze";
        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Número: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Não é um número: " + e.getMessage());
        }
        // tela:fim
    }
}
