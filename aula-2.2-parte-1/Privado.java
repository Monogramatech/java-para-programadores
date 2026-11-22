public class Privado {
    public static void main(String[] args) {
        // tela:Privado
        Conta c = new Conta();
        c.depositar(100);
        c.depositar(-500);
        System.out.println(c.getSaldo());
        // tela:fim
    }
}

// tela:PrivadoClasse
class Conta {
    private double saldo;

    public double getSaldo() { return saldo; }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
}
// tela:fim
