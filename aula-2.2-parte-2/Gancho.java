public class Gancho {
    public static void main(String[] args) {
        // tela:Gancho
        Conta c = new Conta();
        c.setSaldo(-500);
        System.out.println(c.getSaldo());
        // tela:fim
    }
}

// tela:GanchoClasse
class Conta {
    private double saldo;

    public double getSaldo() { return saldo; }
    public void setSaldo(double s) { saldo = s; }
}
// tela:fim
