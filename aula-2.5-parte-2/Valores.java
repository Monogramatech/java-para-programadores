public class Valores {
    public static void main(String[] args) {
        // tela:Valores
        for (StatusPedido s : StatusPedido.values()) {
            System.out.println(s);
        }
        // tela:fim
    }
}

enum StatusPedido { PENDENTE, PAGO, ENVIADO, ENTREGUE }
