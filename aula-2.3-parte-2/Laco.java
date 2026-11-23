public class Laco {
    public static void main(String[] args) {
        // tela:Laco
        Conta[] contas = {
            new Conta("Ana"),
            new Poupanca("Bia"),
            new ContaBonus("Caio")
        };
        contas[0].depositar(50);
        contas[1].depositar(100);
        for (Conta c : contas) {
            System.out.println(c.extrato());
        }
        // tela:fim
    }
}

class Conta {
    private String titular;
    private double saldo;

    public Conta(String titular) { this.titular = titular; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
    public String extrato() { return titular + ": " + saldo; }
}

class Poupanca extends Conta {
    public Poupanca(String titular) { super(titular); }

    @Override
    public String extrato() { return super.extrato() + " (poupança)"; }
}

// tela:LacoBonus
class ContaBonus extends Conta {
    public ContaBonus(String titular) {
        super(titular);
        depositar(10);
    }
}
// tela:fim
