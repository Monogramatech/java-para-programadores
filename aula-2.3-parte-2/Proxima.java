public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Conta a = new Conta("Bia");
        Conta b = new Conta("Bia");
        System.out.println(a.equals(b));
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
