public class SemSuper {
    public static void main(String[] args) { }
}

// tela:SemSuperConta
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
// tela:fim

// tela:SemSuper
class Poupanca extends Conta {
    public void renderJuros() {
        depositar(getSaldo() * 0.01);
    }
}
// tela:fim
