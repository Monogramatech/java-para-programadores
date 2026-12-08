public class Interna {
    public static void main(String[] args) {
        // tela:Interna
        Pedido p = new Pedido("Ana");
        Pedido q = new Pedido("Bruno");
        Pedido.Etiqueta e = p.new Etiqueta();
        System.out.println(e.texto());
        System.out.println(q.new Etiqueta().texto());
        // tela:fim
    }
}

// tela:InternaTipo
class Pedido {
    private final String cliente;
    Pedido(String cliente) { this.cliente = cliente; }

    class Etiqueta {
        String texto() { return "Para: " + cliente; }
    }
}
// tela:fim
