public class SemObjeto {
    public static void main(String[] args) {
        System.out.println(new Pedido.Etiqueta().texto());
    }
}

// tela:SemObjeto
class Pedido {
    private String cliente = "Ana";

    static class Etiqueta {
        String texto() { return "Para: " + cliente; }
    }
}
// tela:fim
