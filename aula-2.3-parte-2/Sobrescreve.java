public class Sobrescreve {
    public static void main(String[] args) {
        // tela:Sobrescreve
        Conta c = new Poupanca("Bia");
        c.depositar(100);
        System.out.println(c.extrato());
        // tela:fim
    }
}

// tela:SobrescreveConta
class Conta {
    private String titular;
    private double saldo;

    public Conta(String titular) { this.titular = titular; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
    public String extrato() { return titular + ": " + saldo; }
}
// tela:fim

// tela:SobrescrevePoupanca
class Poupanca extends Conta {
    public Poupanca(String titular) { super(titular); }

    public String extrato() {
        return getTitular() + ": " + getSaldo() + " (poupança)";
    }
}
// tela:fim
