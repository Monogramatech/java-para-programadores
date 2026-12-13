import java.util.List;

public class Metodo {
    // tela:MetodoDecl
    static <T> T primeiro(List<T> lista) {
        return lista.get(0);
    }
    // tela:fim

    public static void main(String[] args) {
        // tela:Metodo
        String nome = primeiro(List.of("Ana", "Bruno"));
        Integer numero = primeiro(List.of(7, 8));
        System.out.println(nome + " " + numero);
        // tela:fim
    }
}
