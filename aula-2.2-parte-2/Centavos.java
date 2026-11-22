public class Centavos {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.depositar(0.1);
        c.depositar(0.2);
        System.out.println(c.getSaldo());
    }
}

// tela:CentavosClasse
class Conta {
    private long centavos;

    public double getSaldo() { return centavos / 100.0; }

    public void depositar(double valor) {
        if (valor > 0) centavos += Math.round(valor * 100);
    }
}
// tela:fim
