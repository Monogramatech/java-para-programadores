public class Trata {
    public static void main(String[] args) {
        String preco = "cem";
        // tela:Trata
        try {
            int total = Integer.parseInt(preco);
            System.out.println("Total: " + total);
        } catch (NumberFormatException e) {
            System.out.println(
                    "Preço inválido: " + preco);
        }
        // tela:fim
    }
}
