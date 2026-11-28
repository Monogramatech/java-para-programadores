public class Faltando {
    public static void main(String[] args) {
        StatusPedido status = StatusPedido.ENVIADO;
        // tela:Faltando
        String mensagem = switch (status) {
            case PENDENTE -> "Aguardando pagamento";
            case PAGO -> "Separando o pedido";
            case ENVIADO -> "A caminho";
        };
        // tela:fim
        System.out.println(mensagem);
    }
}

enum StatusPedido { PENDENTE, PAGO, ENVIADO, ENTREGUE }
