import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Exercicio {
    public static void main(String[] args) throws IOException {
        Files.writeString(Path.of("compras.txt"), "pão\nleite\ncafé\n");
        // tela:ExercicioAbre
        try (BufferedReader leitor =
                new BufferedReader(new FileReader(
                    "compras.txt",
                    StandardCharsets.UTF_8));
             BufferedWriter saida =
                new BufferedWriter(new FileWriter(
                    "numerada.txt",
                    StandardCharsets.UTF_8))) {
        // tela:fim
            // tela:Exercicio
            int numero = 1;
            String linha = leitor.readLine();
            while (linha != null) {
                saida.write(numero + " " + linha);
                saida.newLine();
                numero++;
                linha = leitor.readLine();
            }
            // tela:fim
        }
        Files.readAllLines(Path.of("numerada.txt")).forEach(System.out::println);
        Files.delete(Path.of("compras.txt"));
        Files.delete(Path.of("numerada.txt"));
    }
}
