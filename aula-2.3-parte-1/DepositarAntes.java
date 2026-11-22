class Conta {
    private String titular;
    private double saldo;
    public Conta(String titular) { this.titular = titular; }
    public void depositar(double valor) { if (valor > 0) saldo += valor; }
}
class ContaBonus extends Conta {
    public ContaBonus(String titular) {
        depositar(10);
        super(titular);
    }
}
public class DepositarAntes { public static void main(String[] a) { new ContaBonus("Caio"); } }
