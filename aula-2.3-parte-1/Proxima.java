public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Conta c = new Poupanca("Bia");
        c.depositar(100);
        c.renderJuros();
        // tela:fim
    }
}

class Conta {
    private String titular;
    private double saldo;

    public Conta(String titular) { this.titular = titular; }
    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
}

class Poupanca extends Conta {
    public Poupanca(String titular) { super(titular); }
    public void renderJuros() { depositar(getSaldo() * 0.01); }
}
