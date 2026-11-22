public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Poupanca p = new Poupanca();
        p.depositar(100);
        p.renderJuros();
        System.out.println(p.getSaldo());
        // tela:fim
    }
}

// tela:GanchoConta
class Conta {
    private double saldo;

    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
}
// tela:fim

// tela:GanchoPoupanca
class Poupanca {
    private double saldo;

    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
    public void renderJuros() { saldo += saldo * 0.01; }
}
// tela:fim
