public class MesmaClasse {
    public static void main(String[] args) {
        Conta a = new Conta(), b = new Conta();
        a.depositar(300);
        b.depositar(100);
        System.out.println(a.temMaisQue(b));
    }
}

class Conta {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    // tela:MesmaClasse
    public boolean temMaisQue(Conta outra) {
        return saldo > outra.saldo;
    }
    // tela:fim
}
