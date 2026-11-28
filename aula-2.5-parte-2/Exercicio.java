public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        for (StatusPedido s : StatusPedido.values()) {
            System.out.println(s + ": " + s.isFinalizado());
        }
        // tela:fim
    }
}

// tela:ExercicioTipo
enum StatusPedido {
    PENDENTE, PAGO, ENVIADO, ENTREGUE;

    public boolean isFinalizado() {
        return this == ENTREGUE;
    }
}
// tela:fim
