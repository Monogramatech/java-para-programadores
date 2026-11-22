public class Soma {
    public static void main(String[] args) {
        double[] notas = {7.5, 8.0, 9.5};
        double total = 0;
        for (double nota : notas) {
            total += nota;
        }
        System.out.println(total);
    }
}
