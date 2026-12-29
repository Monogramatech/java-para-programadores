public class Checked {
    public static void main(String[] args) {
        // tela:CheckedChama
        Conta c = new Conta();
        c.depositar(100);
        c.sacar(500);
        // tela:fim
    }
}

// tela:CheckedClasse
class SaldoInsuficienteException
        extends Exception {
    public SaldoInsuficienteException(
        String mensagem) {
        super(mensagem);
    }
}
// tela:fim

class Conta {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    // tela:Checked
    public void sacar(double valor) {
        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                "saldo insuficiente");
        }
        saldo -= valor;
    }
    // tela:fim
}
