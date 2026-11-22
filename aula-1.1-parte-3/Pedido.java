public class Pedido {
    int limite = 100;

    double calcula(int qtd) {
        var total = qtd * 2.5;
        return total;
    }

    public static void main(String[] args) {
        System.out.println(new Pedido().calcula(4));
    }
}
