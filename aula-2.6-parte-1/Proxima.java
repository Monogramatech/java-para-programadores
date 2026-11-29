public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Pedido.Item item = new Pedido.Item("Livro", 40);
        System.out.println(item);
        // tela:fim
    }
}

// tela:ProximaPedido
class Pedido {
    record Item(String nome, double preco) {}
}
// tela:fim
