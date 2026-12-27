public class Pilha {
    static int divide(int a, int b) {
        return a / b;
    }
    static int rateio(int total, int pessoas) {
        return divide(total, pessoas);
    }
    public static void main(String[] args) {
        System.out.println(rateio(30, 0));
    }
}
