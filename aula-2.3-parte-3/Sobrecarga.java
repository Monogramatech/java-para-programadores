public class Sobrecarga {
    public static void main(String[] args) {
        // tela:Sobrecarga
        Conta a = new Conta("Bia");
        Conta b = new Conta("Bia");
        Object o = b;
        System.out.println(a.equals(b));
        System.out.println(a.equals(o));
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

    // tela:SobrecargaMetodo
    public boolean equals(Conta outra) {
        return titular.equals(outra.titular);
    }
    // tela:fim
}
