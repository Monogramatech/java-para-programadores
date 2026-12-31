public class ComCausa {
    // tela:ComCausa
    static int lePreco(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new PrecoInvalidoException(
                "preço inválido: " + texto, e);
        }
    }
    // tela:fim

    public static void main(String[] args) {
        System.out.println(lePreco("cem"));
    }
}

// tela:Classe
class PrecoInvalidoException
        extends RuntimeException {
    PrecoInvalidoException(
            String msg, Throwable causa) {
        super(msg, causa);
    }
}
// tela:fim
