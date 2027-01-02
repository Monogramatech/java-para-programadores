import java.io.*;

// O mesmo laço do ComBuffer, com o tempo. Uso: java MedeBuffer.java <foto> <copia>
public class MedeBuffer {
    public static void main(String[] args) throws IOException {
        long inicio = System.nanoTime();
        try (InputStream entrada = new FileInputStream(args[0]);
             OutputStream saida = new FileOutputStream(args[1])) {
            byte[] buffer = new byte[8192];
            int lidos = entrada.read(buffer);
            while (lidos != -1) {
                saida.write(buffer, 0, lidos);
                lidos = entrada.read(buffer);
            }
        }
        long ms = (System.nanoTime() - inicio) / 1_000_000;
        System.out.println(ms + " ms");
    }
}
