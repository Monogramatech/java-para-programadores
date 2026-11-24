public class Igual {
    public static void main(String[] args) {
        // tela:Igual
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

    @Override
    public String toString() {
        return "Conta[titular=" + titular + ", saldo=" + saldo + "]";
    }

    // tela:IgualMetodo
    @Override
    public boolean equals(Object o) {
        if (o instanceof Conta c) {
            return titular.equals(c.titular);
        }
        return false;
    }
    // tela:fim
}
