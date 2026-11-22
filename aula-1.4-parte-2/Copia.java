public class Copia {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3};
        for (int n : numeros) {
            n = n * 2;
        }
        for (int n : numeros) {
            System.out.print(n + " ");
        }
    }
}
