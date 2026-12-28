public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Conta c = new Conta();
        c.depositar(100);
        c.sacar(500);
        // tela:fim
    }
}

class Conta {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > saldo) throw new SaldoInsuficienteException("faltam " + (valor - saldo));
        saldo -= valor;
    }
}

class SaldoInsuficienteException extends RuntimeException {
    SaldoInsuficienteException(String msg) { super(msg); }
}
