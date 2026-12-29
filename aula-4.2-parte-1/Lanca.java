public class Lanca {
    public static void main(String[] args) {
        // tela:LancaChama
        Conta c = new Conta();
        c.depositar(100);
        c.sacar(500);
        System.out.println("Entregue: 500 reais");
        // tela:fim
    }
}

class Conta {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    // tela:Lanca
    public void sacar(double valor) {
        if (valor > saldo) {
            throw new RuntimeException(
                "saldo insuficiente");
        }
        saldo -= valor;
    }
    // tela:fim
}
