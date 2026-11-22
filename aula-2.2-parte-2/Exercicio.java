public class Exercicio {
    public static void main(String[] args) {
        // tela:Exercicio
        Conta c = new Conta();
        c.depositar(100);
        System.out.println(c.sacar(30));
        System.out.println(c.sacar(500));
        System.out.println(c.getSaldo());
        // tela:fim
    }
}

class Conta {
    private double saldo;

    public double getSaldo() { return saldo; }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    // tela:Sacar
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }
    // tela:fim
}
