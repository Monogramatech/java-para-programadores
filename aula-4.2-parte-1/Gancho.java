public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Conta c = new Conta();
        c.depositar(100);
        c.sacar(500);
        System.out.println("Entregue: 500 reais");
        // tela:fim
    }
}

class Conta {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    // tela:GanchoSacar
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }
    // tela:fim
}
