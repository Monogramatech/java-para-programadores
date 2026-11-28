public class Digitacao {
    public static void main(String[] args) {
        // tela:Digitacao
        StatusPedido status = StatusPedido.PGAO;
        // tela:fim
        System.out.println(status);
    }
}

enum StatusPedido { PENDENTE, PAGO, ENVIADO, ENTREGUE }
