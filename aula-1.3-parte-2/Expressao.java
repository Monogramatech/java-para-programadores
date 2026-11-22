public class Expressao {
    public static void main(String[] args) {
        int dia = 2;
        String nome = switch (dia) {
            case 1 -> "Segunda";
            case 2 -> "Terça";
            case 3 -> "Quarta";
            default -> "Desconhecido";
        };
        System.out.println(nome);
    }
}
