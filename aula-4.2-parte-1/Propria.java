public class Propria {
    public static void main(String[] args) {
        // tela:Propria
        Conta c = new Conta();
        c.depositar(100);
        try {
            c.sacar(500);
            System.out.println(
                "Entregue: 500 reais");
        } catch (SaldoInsuficienteException e) {
            System.out.println(
                "Saque negado: " + e.getMessage());
        }
        // tela:fim
    }
}

// tela:Classe
class SaldoInsuficienteException
        extends RuntimeException {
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

    // tela:ClasseSacar
    public void sacar(double valor) {
        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                "saldo insuficiente");
        }
        saldo -= valor;
    }
    // tela:fim
}
