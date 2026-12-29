public class Generica {
    public static void main(String[] args) {
        // tela:Generica
        Conta c = null;
        try {
            c.sacar(50);
        } catch (RuntimeException e) {
            System.out.println("Saldo insuficiente");
        }
        // tela:fim
    }
}

class Conta {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    // tela:GenericaSacar
    public void sacar(double valor) {
        if (valor > saldo) {
            throw new RuntimeException(
                "saldo insuficiente");
        }
        saldo -= valor;
    }
    // tela:fim
}
