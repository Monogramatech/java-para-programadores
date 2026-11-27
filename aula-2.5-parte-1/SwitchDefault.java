public class SwitchDefault {
    public static void main(String[] args) {
        String comando = "pausa";
        // tela:SwitchDefault
        String acao = switch (comando) {
            case "start" -> "Iniciando";
            default -> "Comando desconhecido";
        };
        // tela:fim
        System.out.println(acao);
    }
}
