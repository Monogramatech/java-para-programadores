public class SemFim {
    // tela:SemFim
    static int soma(int n) {
        return n + soma(n + 1);
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:SemFimChama
        System.out.println(soma(1));
        // tela:fim
    }
}
