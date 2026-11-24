import java.util.HashSet;
import java.util.Objects;

public class ComHash {
    public static void main(String[] args) {
        // tela:ComHash
        Conta a = new Conta("Bia");
        Conta b = new Conta("Bia");
        var contas = new HashSet<Conta>();
        contas.add(a);
        contas.add(b);
        System.out.println(contas.size());
        System.out.println(a.hashCode());
        System.out.println(b.hashCode());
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

    @Override
    public boolean equals(Object o) {
        if (o instanceof Conta c) {
            return titular.equals(c.titular);
        }
        return false;
    }

    // tela:ComHashMetodo
    @Override
    public int hashCode() {
        return Objects.hash(titular);
    }
    // tela:fim
}
