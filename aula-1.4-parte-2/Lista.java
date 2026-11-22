import java.util.List;

public class Lista {
    public static void main(String[] args) {
        List<String> nomes = List.of("Ana", "Bia", "Caio");
        for (String nome : nomes) {
            System.out.println(nome);
        }
    }
}
