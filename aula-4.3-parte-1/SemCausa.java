public class SemCausa {
    // tela:SemCausa
    static int lePreco(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new PrecoInvalidoException(
                "preço inválido: " + texto);
        }
    }
    // tela:fim

    public static void main(String[] args) {
        System.out.println(lePreco("cem"));
    }
}

class PrecoInvalidoException
        extends RuntimeException {
    PrecoInvalidoException(String msg) {
        super(msg);
    }
}
