public class Evita {
    // tela:Evita
    static void rateio(int total, int pessoas) {
        if (pessoas == 0) {
            System.out.println("Ninguém para dividir.");
            return;
        }
        System.out.println(total / pessoas);
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:EvitaChama
        rateio(30, 3);
        rateio(30, 0);
        // tela:fim
    }
}
