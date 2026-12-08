public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Pedido.Item a = new Pedido.Item("Livro", 40);
        Estoque.Item b = new Estoque.Item("Livro", 12);
        System.out.println(a);
        System.out.println(b);
        // tela:fim
    }
}

// tela:GanchoTipos
class Pedido {
    record Item(String nome, double preco) {}
}

class Estoque {
    record Item(String nome, int quantidade) {}
}
// tela:fim
