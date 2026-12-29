public class ComValor {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.depositar(100);
        // tela:ComValorChama
        try {
            c.sacar(500);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
            System.out.println(
                "Deposite mais " + e.getFalta());
        }
        // tela:fim
    }
}

// tela:ComValor
class SaldoInsuficienteException
        extends RuntimeException {
    private final double falta;

    public SaldoInsuficienteException(
        double falta) {
        super("faltam " + falta);
        this.falta = falta;
    }

    public double getFalta() { return falta; }
}
// tela:fim

class Conta {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    // tela:ComValorSacar
    public void sacar(double valor) {
        if (valor > saldo) {
            throw new SaldoInsuficienteException(valor - saldo);
        }
        saldo -= valor;
    }
    // tela:fim
}
