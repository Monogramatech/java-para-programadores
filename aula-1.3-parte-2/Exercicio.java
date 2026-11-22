public class Exercicio {
    public static void main(String[] args) {
        int nota = 95;
        switch (nota / 10) {
            case 10:
            case 9: System.out.println("A");
            case 8: System.out.println("B"); break;
            default: System.out.println("C");
        }
    }
}
