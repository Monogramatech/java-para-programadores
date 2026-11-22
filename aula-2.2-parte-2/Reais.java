public class Reais {
    public static void main(String[] args) {
        // tela:Uso
        Conta c = new Conta();
        c.depositar(0.1);
        c.depositar(0.2);
        System.out.println(c.getSaldo());
        // tela:fim
    }
}

// tela:ReaisClasse
class Conta {
    private double saldo;

    public double getSaldo() { return saldo; }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
}
// tela:fim
