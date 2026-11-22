public class Herda {
    public static void main(String[] args) {
        // tela:Herda
        Poupanca p = new Poupanca();
        p.depositar(100);
        p.renderJuros();
        System.out.println(p.getSaldo());
        // tela:fim
    }
}

class Conta {
    private double saldo;

    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
}

// tela:HerdaPoupanca
class Poupanca extends Conta {
    public void renderJuros() {
        depositar(getSaldo() * 0.01);
    }
}
// tela:fim
