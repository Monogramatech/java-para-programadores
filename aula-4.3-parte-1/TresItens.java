public class TresItens {
    public static void main(String[] args) {
        String[] precos = {"50", "cem", "30"};
        // tela:TresItens
        int total = 0;
        for (String preco : precos) {
            try {
                total += Integer.parseInt(preco);
            } catch (Exception e) {
            }
        }
        System.out.println("Total: " + total);
        // tela:fim
    }
}
