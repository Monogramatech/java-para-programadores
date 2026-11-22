public class Privado {
    public static void main(String[] args) {
        Poupanca p = new Poupanca();
        p.depositar(100);
        p.renderJuros();
        System.out.println(p.getSaldo());
    }
}

class Conta {
    private double saldo;

    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
}

// tela:Privado
class Poupanca extends Conta {
    public void renderJuros() { saldo += saldo * 0.01; }
}
// tela:fim
