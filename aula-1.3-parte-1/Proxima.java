public class Proxima {
    public static void main(String[] args) {
        int nota = 85;
        String conceito = switch (nota / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            default -> "C";
        };
        System.out.println(conceito);
    }
}
