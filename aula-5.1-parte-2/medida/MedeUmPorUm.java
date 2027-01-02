import java.io.*;

// O mesmo laço do UmPorUm, com o tempo. Uso: java MedeUmPorUm.java <foto> <copia>
public class MedeUmPorUm {
    public static void main(String[] args) throws IOException {
        long inicio = System.nanoTime();
        try (InputStream entrada = new FileInputStream(args[0]);
             OutputStream saida = new FileOutputStream(args[1])) {
            int lido = entrada.read();
            while (lido != -1) {
                saida.write(lido);
                lido = entrada.read();
            }
        }
        long ms = (System.nanoTime() - inicio) / 1_000_000;
        System.out.println(ms + " ms");
    }
}
