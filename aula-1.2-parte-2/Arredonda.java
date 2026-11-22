public class Arredonda {
    public static void main(String[] args) {
        double nota = 9.7;
        long longo = Math.round(nota);
        int arredondada = (int) Math.round(nota);
        System.out.println(longo);
        System.out.println(arredondada);
    }
}
