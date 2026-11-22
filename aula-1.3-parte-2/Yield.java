public class Yield {
    public static void main(String[] args) {
        // tela:Yield
        int nota = 85;
        String conceito = switch (nota / 10) {
            case 10, 9 -> "A";
            case 8 -> {
                boolean alto = nota >= 85;
                yield alto ? "B+" : "B";
            }
            default -> "C";
        };
        System.out.println(conceito);
        // tela:fim
    }
}
