public class Resposta {
    public static void main(String[] args) {
        int nota = 95;
        switch (nota / 10) {
            case 10, 9 -> System.out.println("A");
            case 8 -> System.out.println("B");
            default -> System.out.println("C");
        }
    }
}
