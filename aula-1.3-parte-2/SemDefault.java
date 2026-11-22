public class SemDefault {
    public static void main(String[] args) {
        int dia = 2;
        String nome = switch (dia) {
            case 1 -> "Segunda";
            case 2 -> "Terça";
            case 3 -> "Quarta";
        };
        System.out.println(nome);
    }
}
