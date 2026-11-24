public class Texto {
    public static void main(String[] args) {
        // tela:Texto
        Conta a = new Conta("Bia");
        a.depositar(100);
        System.out.println(a);
        System.out.println("Aberta: " + a);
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

    // tela:TextoMetodo
    @Override
    public String toString() {
        return "Conta[titular=" + titular + ", saldo=" + saldo + "]";
    }
    // tela:fim
}
