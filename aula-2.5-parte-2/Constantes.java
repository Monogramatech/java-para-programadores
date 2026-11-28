public class Constantes {
    public static void main(String[] args) {
        // tela:Constantes
        StatusPedido status = StatusPedido.PAGO;
        if (status == StatusPedido.PAGO) {
            System.out.println("Enviar o pedido");
        }
        System.out.println(status);
        // tela:fim
    }
}

// tela:ConstantesTipo
enum StatusPedido { PENDENTE, PAGO, ENVIADO, ENTREGUE }
// tela:fim
