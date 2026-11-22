public class Proxima {
    public static void main(String[] args) {
        // tela:Proxima
        Conta c = new Conta();
        c.setSaldo(-500);
        System.out.println(c.getSaldo());
        // tela:fim
    }
}

// tela:ProximaClasse
class Conta {
    private double saldo;

    public double getSaldo() { return saldo; }
    public void setSaldo(double s) { saldo = s; }
}
// tela:fim
