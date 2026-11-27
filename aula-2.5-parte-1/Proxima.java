public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        String status = "PGAO";
        if (status.equals("PAGO")) {
            System.out.println("Enviar o pedido");
        } else {
            System.out.println("Aguardando pagamento");
        }
        // tela:fim
    }
}
