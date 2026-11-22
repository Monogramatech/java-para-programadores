public class TextoNull {
    public static void main(String[] args) {
        String comando = null;
        String resposta = switch (comando) {
            case "abrir" -> "Abrindo o arquivo";
            case "sair" -> "Até logo";
            default -> "Comando desconhecido";
        };
        System.out.println(resposta);
    }
}
