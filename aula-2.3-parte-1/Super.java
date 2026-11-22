public class Super {
    public static void main(String[] args) {
        // tela:Super
        Poupanca p = new Poupanca("Bia");
        p.depositar(100);
        p.renderJuros();
        System.out.println(p.getTitular() + ": " + p.getSaldo());
        // tela:fim
    }
}

class Conta {
    private String titular;
    private double saldo;

    public Conta(String titular) { this.titular = titular; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
}

// tela:SuperPoupanca
class Poupanca extends Conta {
    public Poupanca(String titular) {
        super(titular);
    }

    public void renderJuros() {
        depositar(getSaldo() * 0.01);
    }
}
// tela:fim
