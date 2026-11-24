public class Explicito {
    public static void main(String[] args) {
        Conta a = new Conta("Bia");
        System.out.println(a.getTitular());
    }
}

// tela:ExplicitoConta
class Conta extends Object {
    private String titular;
    private double saldo;

    public Conta(String titular) { this.titular = titular; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }
}
// tela:fim
