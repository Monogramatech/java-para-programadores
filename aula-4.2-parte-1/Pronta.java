public class Pronta {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.depositar(100);
        // tela:ProntaChama
        c.sacar(-50);
        // tela:fim
    }
}

class SaldoInsuficienteException extends RuntimeException {
    private final double falta;

    public SaldoInsuficienteException(double falta) {
        super("faltam " + falta);
        this.falta = falta;
    }

    public double getFalta() { return falta; }
}

class Conta {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    // tela:Pronta
    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException(
                "valor inválido: " + valor);
        }
        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                valor - saldo);
        }
        saldo -= valor;
    }
    // tela:fim
}
