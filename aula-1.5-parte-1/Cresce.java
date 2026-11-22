import java.util.Arrays;

public class Cresce {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3};
        int[] maior = Arrays.copyOf(numeros, 5);
        System.out.println(Arrays.toString(maior));
        System.out.println(numeros.length);
    }
}
