public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Pedido p = new Pedido("Ana");
        Pedido.Etiqueta e = new Pedido.Etiqueta(p);
        System.out.println(e.texto());
        // tela:fim
    }
}

// tela:ExercicioTipo
class Pedido {
    private final String cliente;
    Pedido(String cliente) { this.cliente = cliente; }

    static class Etiqueta {
        private final Pedido pedido;
        Etiqueta(Pedido pedido) { this.pedido = pedido; }
        String texto() { return "Para: " + pedido.cliente; }
    }
}
// tela:fim
