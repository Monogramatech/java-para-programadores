public class Dobrando {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3};
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = numeros[i] * 2;
        }
        for (int n : numeros) {
            System.out.print(n + " ");
        }
    }
}
