public class NovoStatus {
    public static void main(String[] args) {
        // tela:NovoStatus
        StatusPedido s = new StatusPedido("Cancelado");
        // tela:fim
        System.out.println(s);
    }
}

enum StatusPedido {
    PENDENTE("Aguardando pagamento"),
    PAGO("Separando o pedido"),
    ENVIADO("A caminho"),
    ENTREGUE("Entregue");

    private final String descricao;
    StatusPedido(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}
