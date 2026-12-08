public class Estatica {
    public static void main(String[] args) {
        // tela:Estatica
        Pedido.Item item = new Pedido.Item("Caneta", 5);
        System.out.println(item.nome + ": " + item.preco);
        // tela:fim
    }
}

// tela:EstaticaTipo
class Pedido {
    static class Item {
        String nome;
        double preco;
        Item(String nome, double preco) {
            this.nome = nome;
            this.preco = preco;
        }
    }
}
// tela:fim
