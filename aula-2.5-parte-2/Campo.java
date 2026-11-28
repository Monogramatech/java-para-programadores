public class Campo {
    public static void main(String[] args) {
        // tela:Campo
        for (StatusPedido s : StatusPedido.values()) {
            System.out.println(s + ": " + s.getDescricao());
        }
        // tela:fim
    }
}

// tela:CampoTipo
enum StatusPedido {
    PENDENTE("Aguardando pagamento"),
    PAGO("Separando o pedido"),
    ENVIADO("A caminho"),
    ENTREGUE("Entregue");

    private final String descricao;
    StatusPedido(String descricao) { this.descricao = descricao; }
    public String getDescricao() { return descricao; }
}
// tela:fim
