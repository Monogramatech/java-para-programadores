public class Escolha {
    public static void main(String[] args) {
        StatusPedido status = StatusPedido.ENVIADO;
        // tela:Escolha
        String mensagem = switch (status) {
            case PENDENTE -> "Aguardando pagamento";
            case PAGO -> "Separando o pedido";
            case ENVIADO -> "A caminho";
            case ENTREGUE -> "Entregue";
        };
        System.out.println(mensagem);
        // tela:fim
    }
}

enum StatusPedido { PENDENTE, PAGO, ENVIADO, ENTREGUE }
