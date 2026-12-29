public class Nula {
    public static void main(String[] args) {
        // tela:Nula
        Conta c = null;
        try {
            c.sacar(50);
        } catch (SaldoInsuficienteException e) {
            System.out.println(
                "Saque negado: " + e.getMessage());
        }
        // tela:fim
    }
}

// tela:NulaClasse
class SaldoInsuficienteException extends RuntimeException {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
// tela:fim

class Conta {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    // tela:NulaSacar
    public void sacar(double valor) {
        if (valor > saldo) {
            throw new SaldoInsuficienteException("saldo insuficiente");
        }
        saldo -= valor;
    }
    // tela:fim
}
