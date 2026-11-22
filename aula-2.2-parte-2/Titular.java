public class Titular {
    public static void main(String[] args) {
        // tela:Titular
        Conta c = new Conta("Ana");
        c.depositar(100);
        System.out.println(c.getTitular() + ": " + c.getSaldo());
        // tela:fim
    }
}

// tela:TitularClasse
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
