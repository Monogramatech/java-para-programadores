public class Resposta {
    // tela:Resposta
    static int quantidade(String texto) {
        return Integer.parseInt(texto);
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:UsaResposta
        int n = quantidade("duas");
        System.out.println("Quantidade: " + n);
        // tela:fim
    }
}
