public class Exercicio {
    // tela:Exercicio
    static int quantidade(String texto) {
        int n = 0;
        try {
            n = Integer.parseInt(texto);
        } catch (Exception e) {
        }
        return n;
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:UsaQuantidade
        int n = quantidade("duas");
        System.out.println("Quantidade: " + n);
        // tela:fim
    }
}
