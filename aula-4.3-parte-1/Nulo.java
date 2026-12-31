public class Nulo {
    public static void main(String[] args) {
        String preco = null;
        // tela:Nulo
        try {
            int total =
                    Integer.parseInt(preco.trim());
            System.out.println("Total: " + total);
        } catch (NumberFormatException e) {
            System.out.println(
                    "Preço inválido: " + preco);
        }
        // tela:fim
    }
}
