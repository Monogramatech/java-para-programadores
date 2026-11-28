public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        String status = "PGAO";
        if (status.equals("PAGO")) {
            System.out.println("Enviar o pedido");
        } else {
            System.out.println("Aguardando pagamento");
        }
        // tela:fim
    }
}
