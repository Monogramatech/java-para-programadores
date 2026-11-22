public class Resposta {
    public static void main(String[] args) {
        Integer soma = 100 + 200;
        Integer esperado = 300;
        System.out.println(soma == esperado);
        System.out.println(soma.equals(esperado));
    }
}
